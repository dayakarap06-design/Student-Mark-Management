const API = '/api/v1/marks';
const PASS_MARK = 40;
const DISTINCTION_MARK = 75;

const el = id => document.getElementById(id);
const markModal = new bootstrap.Modal(el('markModal'));
const deleteModal = new bootstrap.Modal(el('deleteModal'));
let deleteId = null;

// ---------- helpers ----------
function escapeHtml(s) {
  return String(s ?? '').replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
}

function showAlert(message, type = 'success') {
  const box = el('alertBox');
  box.innerHTML = `<div class="alert alert-${type} alert-dismissible fade show" role="alert">
      ${escapeHtml(message)}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div>`;
  setTimeout(() => { box.innerHTML = ''; }, 5000);
}

// Throws an Error with the backend "message" when response is not OK; safe for empty bodies (204)
async function request(url, options = {}) {
  const res = await fetch(url, options);
  if (!res.ok) {
    let msg = `Request failed (${res.status})`;
    try { const body = await res.json(); if (body && body.message) msg = body.message; } catch (e) { /* empty body */ }
    throw new Error(msg);
  }
  if (res.status === 204) return null;
  return res.json();
}

function gradeBadge(marks) {
  if (marks >= DISTINCTION_MARK) return '<span class="badge bg-success">Distinction</span>';
  if (marks >= PASS_MARK) return '<span class="badge bg-primary">Pass</span>';
  return '<span class="badge bg-danger">Fail</span>';
}

// ---------- rendering ----------
function render(list, label) {
  el('viewLabel').textContent = 'Showing: ' + label;
  el('countLabel').textContent = list.length + ' record(s)';
  el('btnBack').classList.toggle('d-none', label === 'All records');
  const tbody = el('markTable');
  if (!list.length) {
    tbody.innerHTML = '<tr><td colspan="7" class="text-center text-muted py-4">No records found</td></tr>';
    return;
  }
  tbody.innerHTML = list.map(m => `
    <tr>
      <td>${m.studentId}</td>
      <td>${escapeHtml(m.studentName)}</td>
      <td>${escapeHtml(m.subject)}</td>
      <td class="marks-cell">${m.marks}</td>
      <td>${gradeBadge(m.marks)}</td>
      <td>${escapeHtml(m.examDate)}</td>
      <td class="text-end">
        <button class="btn btn-sm btn-outline-primary btn-icon" onclick="openEdit(${m.studentId})" title="Edit"><i class="bi bi-pencil-square"></i></button>
        <button class="btn btn-sm btn-outline-danger btn-icon" onclick="openDelete(${m.studentId}, '${escapeHtml(m.studentName).replace(/'/g, '&#39;')}')" title="Delete"><i class="bi bi-trash"></i></button>
      </td>
    </tr>`).join('');
}

// ---------- load / reports ----------
async function loadAll() {
  try { render(await request(API), 'All records'); }
  catch (e) { showAlert(e.message, 'danger'); render([], 'All records'); }
}

async function runReport(path, params, label) {
  try {
    const qs = new URLSearchParams(params).toString();
    render(await request(`${API}/reports/${path}?${qs}`), label);
  } catch (e) { showAlert(e.message, 'danger'); }
}

// inline error under a report field
function fieldError(inputId, msg) {
  const input = el(inputId), err = el(inputId + 'Err');
  err.textContent = msg || '';
  err.classList.toggle('d-none', !msg);
  input.classList.toggle('is-invalid', !!msg);
}
['minMarks', 'subjectFilter', 'topLimit'].forEach(id =>
  el(id).addEventListener('input', () => fieldError(id, '')));

el('btnThreshold').addEventListener('click', () => {
  const v = el('minMarks').value;
  if (v === '' || Number(v) < 0 || Number(v) > 100) {
    return fieldError('minMarks', 'Enter minimum marks between 0 and 100');
  }
  fieldError('minMarks', '');
  runReport('threshold', { minMarks: v }, `Marks >= ${v}`);
});

el('btnSubject').addEventListener('click', () => {
  const v = el('subjectFilter').value.trim();
  if (!v) return fieldError('subjectFilter', 'Enter a subject to search');
  fieldError('subjectFilter', '');
  runReport('subject', { subject: v }, `Subject = ${v}`);
});

el('btnTop').addEventListener('click', () => {
  const v = el('topLimit').value;
  if (v === '' || Number(v) < 1) return fieldError('topLimit', 'Enter a limit of 1 or more');
  fieldError('topLimit', '');
  runReport('top', { limit: v }, `Top ${v} scorer(s)`);
});

el('btnClear').addEventListener('click', () => {
  ['minMarks', 'subjectFilter', 'topLimit'].forEach(id => { el(id).value = ''; fieldError(id, ''); });
  loadAll();
});

// Back button: returns from a report view to the full list
el('btnBack').addEventListener('click', () => el('btnClear').click());

// ---------- add / edit ----------
function resetForm() {
  el('markForm').reset();
  el('markForm').classList.remove('was-validated');
  el('formError').classList.add('d-none');
  el('studentId').value = '';
}

el('btnAdd').addEventListener('click', () => {
  resetForm();
  el('modalTitle').textContent = 'Add Mark';
  markModal.show();
});

async function openEdit(id) {
  try {
    const m = await request(`${API}/${id}`);
    resetForm();
    el('modalTitle').textContent = 'Edit Mark (ID ' + id + ')';
    el('studentId').value = m.studentId;
    el('studentName').value = m.studentName;
    el('subject').value = m.subject;
    el('marks').value = m.marks;
    el('examDate').value = m.examDate;
    markModal.show();
  } catch (e) { showAlert(e.message, 'danger'); }
}

el('markForm').addEventListener('submit', async ev => {
  ev.preventDefault();
  const form = ev.target;
  const marks = Number(el('marks').value);
  const nameOk = el('studentName').value.trim() !== '';
  const subjOk = el('subject').value.trim() !== '';
  const marksOk = el('marks').value !== '' && marks >= 0 && marks <= 100;
  const dateOk = el('examDate').value !== '';
  form.classList.add('was-validated');
  if (!(nameOk && subjOk && marksOk && dateOk)) return;

  const payload = {
    studentName: el('studentName').value.trim(),
    subject: el('subject').value.trim(),
    marks: marks,
    examDate: el('examDate').value
  };
  const id = el('studentId').value;
  el('btnSave').disabled = true;
  try {
    await request(id ? `${API}/${id}` : API, {
      method: id ? 'PUT' : 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload)
    });
    markModal.hide();
    showAlert(id ? 'Record updated successfully' : 'Record added successfully');
    loadAll();
  } catch (e) {
    el('formError').textContent = e.message;
    el('formError').classList.remove('d-none');
  } finally {
    el('btnSave').disabled = false;
  }
});

// ---------- delete ----------
function openDelete(id, name) {
  deleteId = id;
  el('deleteText').innerHTML = `Delete the record of <b>${name}</b> (ID ${id})?`;
  deleteModal.show();
}

el('btnConfirmDelete').addEventListener('click', async () => {
  try {
    await request(`${API}/${deleteId}`, { method: 'DELETE' });
    deleteModal.hide();
    showAlert('Record deleted');
    loadAll();
  } catch (e) {
    deleteModal.hide();
    showAlert(e.message, 'danger');
  }
});

loadAll();