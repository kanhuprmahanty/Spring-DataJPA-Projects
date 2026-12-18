import { useCallback, useEffect, useMemo, useState } from 'react'
import {
  Activity, ArrowDown, ArrowUp, ArrowUpDown, BadgeIndianRupee, BriefcaseBusiness,
  ChevronLeft, ChevronRight, CirclePlus, Database, Edit3, Filter, Layers3,
  LayoutDashboard, LoaderCircle, Mail, MoreHorizontal, Search, ShieldCheck,
  Sparkles, Trash2, Users, X, Building2, RefreshCw, SlidersHorizontal
} from 'lucide-react'
import { api } from './api'

const money = (value) => new Intl.NumberFormat('en-IN', { style: 'currency', currency: 'INR', maximumFractionDigits: 0 }).format(value || 0)
const initials = (name = '') => name.split(' ').map(part => part[0]).slice(0, 2).join('').toUpperCase()
const palette = ['violet', 'cyan', 'pink', 'blue', 'orange']

const emptyForm = { name: '', email: '', role: '', salary: '', departmentId: '' }

function StatCard({ icon: Icon, label, value, note, tone }) {
  return <div className={`stat-card glass ${tone}`}>
    <div className="stat-top"><span className="stat-icon"><Icon size={19} /></span><span className="stat-note">{note}</span></div>
    <div className="stat-value">{value}</div><div className="stat-label">{label}</div>
  </div>
}

function EmployeeModal({ employee, departments, onClose, onSave }) {
  const [form, setForm] = useState(employee ? {
    name: employee.name, email: employee.email, role: employee.role,
    salary: employee.salary, departmentId: employee.departmentId
  } : emptyForm)
  const [saving, setSaving] = useState(false)
  const [error, setError] = useState('')
  const change = (key, value) => setForm(current => ({ ...current, [key]: value }))

  async function submit(event) {
    event.preventDefault()
    setSaving(true); setError('')
    try {
      await onSave({ ...form, salary: Number(form.salary), departmentId: Number(form.departmentId) })
      onClose()
    } catch (e) { setError(e.message) }
    finally { setSaving(false) }
  }

  return <div className="modal-backdrop" onMouseDown={e => e.target === e.currentTarget && onClose()}>
    <form className="modal glass" onSubmit={submit}>
      <div className="modal-head"><div><span className="eyebrow">{employee ? 'UPDATE RECORD' : 'NEW DATABASE ENTRY'}</span><h2>{employee ? 'Edit employee' : 'Add employee'}</h2></div><button type="button" className="icon-btn" onClick={onClose}><X size={18}/></button></div>
      <div className="form-grid">
        <label>Full name<input required maxLength="100" value={form.name} onChange={e => change('name', e.target.value)} placeholder="e.g. Aisha Sharma"/></label>
        <label>Email address<input required type="email" value={form.email} onChange={e => change('email', e.target.value)} placeholder="name@company.com"/></label>
        <label>Job title<input required value={form.role} onChange={e => change('role', e.target.value)} placeholder="e.g. Java Developer"/></label>
        <label>Annual salary (INR)<input required min="0" type="number" value={form.salary} onChange={e => change('salary', e.target.value)} placeholder="750000"/></label>
        <label className="full-field">Department<select required value={form.departmentId} onChange={e => change('departmentId', e.target.value)}><option value="">Select department</option>{departments.map(d => <option key={d.id} value={d.id}>{d.name}</option>)}</select></label>
      </div>
      {error && <div className="form-error">{error}</div>}
      <div className="modal-actions"><button type="button" className="btn btn-quiet" onClick={onClose}>Cancel</button><button className="btn btn-primary" disabled={saving}>{saving && <LoaderCircle className="spin" size={16}/>} {saving ? 'Saving...' : employee ? 'Save changes' : 'Create employee'}</button></div>
    </form>
  </div>
}

function DetailPanel({ employee, onClose, onEdit }) {
  if (!employee) return null
  return <div className="modal-backdrop" onMouseDown={e => e.target === e.currentTarget && onClose()}>
    <div className="detail-panel glass">
      <div className="modal-head"><div><span className="eyebrow">RECORD INSPECTOR</span><h2>Employee details</h2></div><button className="icon-btn" onClick={onClose}><X size={18}/></button></div>
      <div className="detail-person"><div className="avatar avatar-large">{initials(employee.name)}</div><div><h3>{employee.name}</h3><p>{employee.role}</p></div></div>
      <div className="detail-list">
        <div><span>Email</span><strong>{employee.email}</strong></div>
        <div><span>Department</span><strong>{employee.department}</strong></div>
        <div><span>Salary</span><strong>{money(employee.salary)}</strong></div>
        <div><span>Record version</span><strong>v{employee.version ?? 0}</strong></div>
        <div><span>Created by</span><strong>{employee.createdBy || '—'}</strong></div>
        <div><span>Created at</span><strong>{employee.createdAt ? new Date(employee.createdAt).toLocaleString() : '—'}</strong></div>
        <div><span>Last updated</span><strong>{employee.updatedAt ? new Date(employee.updatedAt).toLocaleString() : '—'}</strong></div>
      </div>
      <button className="btn btn-primary detail-edit" onClick={() => onEdit(employee)}><Edit3 size={16}/> Edit record</button>
    </div>
  </div>
}

export default function App() {
  const [stats, setStats] = useState(null)
  const [departments, setDepartments] = useState([])
  const [pageData, setPageData] = useState({ content: [], totalElements: 0, totalPages: 0, number: 0, size: 8 })
  const [query, setQuery] = useState('')
  const [departmentId, setDepartmentId] = useState('')
  const [minSalary, setMinSalary] = useState('')
  const [sort, setSort] = useState('name')
  const [direction, setDirection] = useState('asc')
  const [page, setPage] = useState(0)
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
  const [modal, setModal] = useState(null)
  const [selected, setSelected] = useState(null)
  const [toast, setToast] = useState('')

  const load = useCallback(async () => {
    setLoading(true); setError('')
    try {
      const [data, dash, deps] = await Promise.all([
        api.employees({ q: query, departmentId, minSalary, page, size: 8, sort, direction }),
        api.dashboard(), api.departments()
      ])
      setPageData(data); setStats(dash); setDepartments(deps)
    } catch (e) { setError(e.message) }
    finally { setLoading(false) }
  }, [query, departmentId, minSalary, page, sort, direction])

  useEffect(() => { const timer = setTimeout(load, 250); return () => clearTimeout(timer) }, [load])
  useEffect(() => { if (!toast) return; const timer = setTimeout(() => setToast(''), 3000); return () => clearTimeout(timer) }, [toast])

  async function saveEmployee(body) {
    if (modal?.employee) await api.update(modal.employee.id, body)
    else await api.create(body)
    setToast(modal?.employee ? 'Employee updated successfully' : 'New employee added to database')
    await load()
  }
  async function deleteEmployee(employee) {
    if (!window.confirm(`Delete ${employee.name} from the database?`)) return
    try { await api.remove(employee.id); setToast('Employee record deleted'); await load() }
    catch (e) { setError(e.message) }
  }
  async function inspect(employee) {
    try { setSelected(await api.employee(employee.id)) } catch (e) { setError(e.message) }
  }
  function chooseSort(field) {
    if (sort === field) setDirection(direction === 'asc' ? 'desc' : 'asc')
    else { setSort(field); setDirection('asc') }
    setPage(0)
  }
  const totalPages = pageData.totalPages || 0
  const visibleStart = pageData.totalElements ? page * pageData.size + 1 : 0
  const visibleEnd = Math.min((page + 1) * pageData.size, pageData.totalElements)
  const deptCount = stats?.departments?.length || 0

  return <div className="app-shell">
    <div className="ambient ambient-one"/><div className="ambient ambient-two"/><div className="ambient ambient-three"/>
    <aside className="sidebar glass">
      <div className="brand"><div className="brand-mark"><Database size={21}/></div><div><strong>DataSphere</strong><span>NEXUS PLATFORM</span></div></div>
      <div className="side-caption">WORKSPACE</div>
      <button className="nav-item active"><LayoutDashboard size={18}/> Overview <span className="nav-pip"/></button>
      <button className="nav-item" onClick={() => document.getElementById('employee-table')?.scrollIntoView({ behavior: 'smooth' })}><Users size={18}/> Employees</button>
      <button className="nav-item" onClick={() => document.getElementById('department-section')?.scrollIntoView({ behavior: 'smooth' })}><Building2 size={18}/> Departments</button>
      <div className="side-divider"/>
      <div className="side-caption">DATABASE ENGINE</div>
      <div className="engine-status"><span className="status-dot"/><div><b>MySQL 8.4</b><small>Connected · Live</small></div></div>
      <div className="engine-status"><span className="status-dot purple"/><div><b>Spring Data JPA</b><small>Hibernate ORM</small></div></div>
      <div className="sidebar-bottom"><div className="mini-profile"><div className="profile-avatar">DN</div><div><b>Demo Workspace</b><small>Administrator</small></div><MoreHorizontal size={18}/></div><span className="version-tag">DATASPHERE NEXUS · 1.0</span></div>
    </aside>

    <main className="main-content">
      <header className="topbar"><div className="breadcrumb">Workspace <span>/</span> <b>Overview</b></div><div className="top-actions"><div className="live-pill"><span className="status-dot"/> All systems operational</div><button className="icon-btn refresh-btn" onClick={load} title="Refresh data"><RefreshCw size={17}/></button><div className="top-avatar">K</div></div></header>
      <section className="welcome-row"><div><div className="eyebrow"><Sparkles size={13}/> DATABASE MANAGEMENT STUDIO</div><h1>Your data, <span>in focus.</span></h1><p>Manage your people, explore insights, and keep every record in sync.</p></div><button className="btn btn-primary add-main" onClick={() => setModal({ employee: null })}><CirclePlus size={17}/> Add employee</button></section>

      {error && <div className="error-banner"><Activity size={17}/><span>{error}</span><button onClick={() => setError('')}><X size={16}/></button></div>}

      <section className="stats-grid">
        <StatCard icon={Users} label="Total employees" value={stats?.totalEmployees ?? '—'} note="Live records" tone="tone-violet"/>
        <StatCard icon={Building2} label="Departments" value={stats?.totalDepartments ?? '—'} note={`${deptCount} active groups`} tone="tone-cyan"/>
        <StatCard icon={BadgeIndianRupee} label="Average salary" value={stats ? money(stats.averageSalary) : '—'} note="Across all records" tone="tone-pink"/>
        <StatCard icon={ShieldCheck} label="Database status" value="Healthy" note="MySQL connected" tone="tone-green"/>
      </section>

      <section className="content-grid">
        <div className="table-card glass" id="employee-table">
          <div className="section-heading"><div><div className="eyebrow">PEOPLE DIRECTORY</div><h2>Employee records <span className="count-chip">{pageData.totalElements}</span></h2><p>Search, filter, sort and manage your database entries.</p></div><button className="btn btn-outline" onClick={() => setModal({ employee: null })}><CirclePlus size={16}/> Add new</button></div>
          <div className="filter-bar">
            <div className="search-box"><Search size={17}/><input value={query} onChange={e => { setQuery(e.target.value); setPage(0) }} placeholder="Search name or email..."/>{query && <button onClick={() => setQuery('')}><X size={14}/></button>}</div>
            <div className="select-wrap"><Filter size={15}/><select value={departmentId} onChange={e => { setDepartmentId(e.target.value); setPage(0) }}><option value="">All departments</option>{departments.map(d => <option key={d.id} value={d.id}>{d.name}</option>)}</select></div>
            <div className="salary-filter"><span>₹</span><input type="number" min="0" value={minSalary} onChange={e => { setMinSalary(e.target.value); setPage(0) }} placeholder="Min salary"/></div>
          </div>
          <div className="table-wrap">
            <table><thead><tr>
              <th><button onClick={() => chooseSort('name')}>EMPLOYEE <ArrowUpDown size={12}/></button></th>
              <th>DEPARTMENT</th><th>ROLE</th><th><button onClick={() => chooseSort('salary')}>SALARY <ArrowUpDown size={12}/></button></th><th>STATUS</th><th>ACTIONS</th>
            </tr></thead>
            <tbody>
              {loading ? <tr><td colSpan="6"><div className="loading-state"><LoaderCircle className="spin" size={22}/> Loading database records...</div></td></tr> :
               pageData.content.length === 0 ? <tr><td colSpan="6"><div className="empty-state"><Database size={26}/><b>No records found</b><span>Try changing your search or add a new employee.</span></div></td></tr> :
               pageData.content.map((employee, index) => <tr key={employee.id}>
                <td><button className="employee-cell" onClick={() => inspect(employee)}><span className={`avatar ${palette[(employee.id - 1) % palette.length]}`}>{initials(employee.name)}</span><span><b>{employee.name}</b><small><Mail size={11}/>{employee.email}</small></span></button></td>
                <td><span className="department-pill">{employee.department}</span></td>
                <td className="role-cell">{employee.role}</td>
                <td className="salary-cell">{money(employee.salary)}</td>
                <td><span className="active-status"><i/> Active</span></td>
                <td><div className="row-actions"><button title="View details" onClick={() => inspect(employee)}><MoreHorizontal size={16}/></button><button title="Edit" onClick={() => setModal({ employee })}><Edit3 size={15}/></button><button title="Delete" className="delete-action" onClick={() => deleteEmployee(employee)}><Trash2 size={15}/></button></div></td>
              </tr>)}
            </tbody></table>
          </div>
          <div className="table-footer"><span>Showing <b>{visibleStart}–{visibleEnd}</b> of <b>{pageData.totalElements}</b> records</span><div className="pagination"><button disabled={page <= 0 || loading} onClick={() => setPage(p => p - 1)}><ChevronLeft size={16}/></button><span>Page <b>{totalPages ? page + 1 : 0}</b> of <b>{totalPages}</b></span><button disabled={page + 1 >= totalPages || loading} onClick={() => setPage(p => p + 1)}><ChevronRight size={16}/></button></div></div>
        </div>

        <aside className="right-column">
          <div className="insight-card glass" id="department-section"><div className="card-title"><div><div className="eyebrow">DISTRIBUTION</div><h3>Departments</h3></div><Layers3 size={18}/></div>
            {stats?.departments?.map((d, i) => <div className="dept-row" key={d.department}><div className="dept-line"><span>{d.department}</span><b>{d.employees}</b></div><div className="progress-track"><div className={`progress-fill fill-${i % 4}`} style={{ width: `${stats.totalEmployees ? d.employees / stats.totalEmployees * 100 : 0}%` }}/></div><small>{money(d.averageSalary)} avg. salary</small></div>)}
          </div>
          <div className="tech-card glass"><div className="tech-orb"><Database size={23}/></div><div className="eyebrow">UNDER THE HOOD</div><h3>Built for learning.</h3><p>Explore real Spring Data JPA patterns through a live, interactive workspace.</p><div className="tech-tags"><span>Spring Boot</span><span>Hibernate</span><span>MySQL</span><span>React</span></div></div>
          <div className="activity-card glass"><div className="card-title"><div><div className="eyebrow">SYSTEM HEALTH</div><h3>Live connection</h3></div><Activity size={18}/></div><div className="health-row"><span className="status-dot"/> API service <b>Online</b></div><div className="health-row"><span className="status-dot"/> MySQL database <b>Connected</b></div><div className="health-row"><span className="status-dot"/> JPA persistence <b>Active</b></div></div>
        </aside>
      </section>
      <footer className="footer"><span>© 2026 DataSphere Nexus</span><span><span className="status-dot"/> Connected to MySQL · Spring Data JPA</span></footer>
    </main>

    {modal && <EmployeeModal employee={modal.employee} departments={departments} onClose={() => setModal(null)} onSave={saveEmployee}/>}
    {selected && <DetailPanel employee={selected} onClose={() => setSelected(null)} onEdit={employee => { setSelected(null); setModal({ employee }) }}/>}
    {toast && <div className="toast"><span className="status-dot"/>{toast}</div>}
  </div>
}
