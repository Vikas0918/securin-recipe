import React, { useEffect, useState } from 'react'
import RecipeTable from './components/RecipeTable'
import RecipeDrawer from './components/RecipeDrawer'

export default function App() {
  const [selected, setSelected] = useState(null)
  const [drawerOpen, setDrawerOpen] = useState(false)

  return (
    <div className="p-4 max-w-6xl mx-auto">
      <h1 className="text-2xl font-bold mb-4">Recipe Browser</h1>
      <RecipeTable onRowClick={(r) => { setSelected(r); setDrawerOpen(true); }} />
      <RecipeDrawer open={drawerOpen} onClose={() => setDrawerOpen(false)} recipe={selected} />
    </div>
  )
}
