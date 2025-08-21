import * as React from 'react'
import RatingStars from './RatingStars'
import { fetchRecipes, searchRecipes } from '../api'

export default function RecipeTable({ onRowClick }) {
  const [rows, setRows] = React.useState([])
  const [page, setPage] = React.useState(1)
  const [limit, setLimit] = React.useState(15)
  const [total, setTotal] = React.useState(0)
  const [loading, setLoading] = React.useState(false)

  const [title, setTitle] = React.useState('')
  const [cuisine, setCuisine] = React.useState('')
  const [rating, setRating] = React.useState('')
  const [totalTime, setTotalTime] = React.useState('')
  const [calories, setCalories] = React.useState('')

  const load = React.useCallback(async () => {
    setLoading(true)
    try {
      const data = await fetchRecipes(page, limit)
      setRows(data.data)
      setTotal(data.total)
    } finally {
      setLoading(false)
    }
  }, [page, limit])

  React.useEffect(() => { load() }, [load])

  const onSearch = async () => {
    setLoading(true)
    try {
      const params = {}
      if (title) params.title = title
      if (cuisine) params.cuisine = cuisine
      if (rating) params.rating = rating
      if (totalTime) params.total_time = totalTime
      if (calories) params.calories = calories
      const data = await searchRecipes(params)
      setRows(data.data)
      setTotal(data.data.length)
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="space-y-4">
      <div className="grid grid-cols-1 md:grid-cols-5 gap-2">
        <input className="border rounded-lg px-3 py-2" placeholder="Title (contains)"
               value={title} onChange={e => setTitle(e.target.value)} />
        <input className="border rounded-lg px-3 py-2" placeholder="Cuisine (exact)"
               value={cuisine} onChange={e => setCuisine(e.target.value)} />
        <input className="border rounded-lg px-3 py-2" placeholder="Rating (e.g. >=4.5)"
               value={rating} onChange={e => setRating(e.target.value)} />
        <input className="border rounded-lg px-3 py-2" placeholder="Total Time (e.g. <=60)"
               value={totalTime} onChange={e => setTotalTime(e.target.value)} />
        <div className="flex gap-2">
          <input className="border rounded-lg px-3 py-2 flex-1" placeholder="Calories (e.g. <=400)"
                 value={calories} onChange={e => setCalories(e.target.value)} />
          <button onClick={onSearch} className="px-3 py-2 rounded-lg bg-black text-white">Search</button>
        </div>
      </div>

      <div className="bg-white rounded-xl shadow overflow-hidden">
        <table className="min-w-full text-sm">
          <thead className="bg-gray-100">
            <tr>
              <th className="text-left px-4 py-2">Title</th>
              <th className="text-left px-4 py-2">Cuisine</th>
              <th className="text-left px-4 py-2">Rating</th>
              <th className="text-left px-4 py-2">Total Time</th>
              <th className="text-left px-4 py-2">Serves</th>
            </tr>
          </thead>
          <tbody>
            {rows.length === 0 && (
              <tr><td className="px-4 py-6 text-center text-gray-500" colSpan={5}>
                {loading ? 'Loading...' : 'No results found'}
              </td></tr>
            )}
            {rows.map(r => (
              <tr key={r.id} className="border-t hover:bg-gray-50 cursor-pointer" onClick={() => onRowClick && onRowClick(r)}>
                <td className="px-4 py-2">{(r.title || '').length > 60 ? (r.title.slice(0,60) + '…') : (r.title || '—')}</td>
                <td className="px-4 py-2">{r.cuisine || '—'}</td>
                <td className="px-4 py-2"><RatingStars value={r.rating} /></td>
                <td className="px-4 py-2">{r.totalTime ?? '—'}</td>
                <td className="px-4 py-2">{r.serves || '—'}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      <div className="flex items-center justify-between">
        <div className="text-sm text-gray-600">Total: {total}</div>
        <div className="flex items-center gap-2">
          <label className="text-sm">Per page</label>
          <select className="border rounded-lg px-2 py-1" value={limit} onChange={e => { setLimit(parseInt(e.target.value)); setPage(1); }}>
            {[15,20,30,40,50].map(n => <option key={n} value={n}>{n}</option>)}
          </select>
          <div className="flex gap-2">
            <button className="px-3 py-1 border rounded-lg" onClick={() => setPage(p => Math.max(1, p-1))}>Prev</button>
            <div className="px-2">Page {page}</div>
            <button className="px-3 py-1 border rounded-lg" onClick={() => setPage(p => p+1)}>Next</button>
          </div>
          <button className="px-3 py-1 border rounded-lg" onClick={load}>Refresh</button>
        </div>
      </div>
    </div>
  )
}
