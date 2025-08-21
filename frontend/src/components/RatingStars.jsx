import * as React from 'react'
import Rating from '@mui/material/Rating'

export default function RatingStars({ value }) {
  const v = typeof value === 'number' ? value : 0
  return <Rating name="read-only" precision={0.5} value={v} readOnly />
}
