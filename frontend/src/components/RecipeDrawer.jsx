import * as React from 'react'
import Drawer from '@mui/material/Drawer'

export default function RecipeDrawer({ open, onClose, recipe }) {
  if (!recipe) return null
  const nutrients = (() => { try { return JSON.parse(recipe.nutrients || '{}') } catch { return {} } })()

  const nutrientFields = [
    'calories','carbohydrateContent','cholesterolContent','fiberContent','proteinContent',
    'saturatedFatContent','sodiumContent','sugarContent','fatContent'
  ]

  return (
    <Drawer anchor="right" open={open} onClose={onClose}>
      <div className="w-[420px] p-4 space-y-3">
        <div>
          <h2 className="text-xl font-semibold">{recipe.title}</h2>
          <p className="text-sm text-gray-500">{recipe.cuisine || '—'}</p>
        </div>
        <div className="grid grid-cols-2 gap-2">
          <div className="bg-white rounded-xl p-3 shadow"><div className="text-xs text-gray-500">Total Time</div><div className="text-base">{recipe.totalTime ?? '—'} min</div></div>
          <div className="bg-white rounded-xl p-3 shadow"><div className="text-xs text-gray-500">Serves</div><div className="text-base">{recipe.serves || '—'}</div></div>
          <div className="bg-white rounded-xl p-3 shadow"><div className="text-xs text-gray-500">Prep Time</div><div className="text-base">{recipe.prepTime ?? '—'} min</div></div>
          <div className="bg-white rounded-xl p-3 shadow"><div className="text-xs text-gray-500">Cook Time</div><div className="text-base">{recipe.cookTime ?? '—'} min</div></div>
        </div>
        <div className="bg-white rounded-xl p-4 shadow">
          <div className="text-sm font-medium mb-2">Description</div>
          <p className="text-sm text-gray-700 whitespace-pre-wrap">{recipe.description || '—'}</p>
        </div>
        <div className="bg-white rounded-xl p-4 shadow">
          <div className="text-sm font-medium mb-2">Nutrients</div>
          <table className="w-full text-sm">
            <thead>
              <tr className="text-left text-gray-500">
                <th className="py-1">Field</th>
                <th className="py-1">Value</th>
              </tr>
            </thead>
            <tbody>
              {nutrientFields.map((k) => (
                <tr key={k} className="border-t">
                  <td className="py-1 pr-2">{k}</td>
                  <td className="py-1">{nutrients?.[k] ?? '—'}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </Drawer>
  )
}
