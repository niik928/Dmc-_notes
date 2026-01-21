const express = require('express')
const cors = require('cors')

const app = express()
app.use(cors())
app.use(express.json())

// GET
app.get('/', (request, response) => {
  console.log(`get api is called`)
  response.send({
    status: 'success',
    data: 'data1',
  })
})

// POST
app.post('/', (request, response) => {
  const { name, address } = request.body
  console.log(`POST api is called`)
  console.log(`Name: ${name}, Address: ${address}`)
  response.send({
    status: 'success',
    data: 'data2',
  })
})

app.listen(4000, () => {
  console.log('Server is running on port 4000')
})
