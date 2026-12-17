function DynamicComponent({ onDataChange, formData, taskId }) {
  const [localData, setLocalData] = React.useState(formData || {})

  const handleChange = (e) => {
    const { name, value } = e.target
    const newData = { ...localData, [name]: value }
    setLocalData(newData)
    if (onDataChange) {
      onDataChange(newData)
    }
  }

  // Matches the computed style of the "Business Key (Optional)" input
  // on the Status tab of the process start dialog (crp-flowable-ui):
  // .form-group input { width:100%; padding:12px 15px; border:2px solid #444;
  //   border-radius:6px; font-size:14px; box-sizing:border-box;
  //   background-color:#1a1a1a; color:#fff }
  const inputStyle = {
    width: '100%',
    maxWidth: '100%',
    boxSizing: 'border-box',
    padding: '12px 15px',
    border: '2px solid #444444',
    borderRadius: '6px',
    backgroundColor: '#1a1a1a',
    color: '#ffffff',
    fontSize: '14px',
    fontFamily: 'inherit',
    transition: 'border-color .3s ease'
  }

  return React.createElement(
    'div',
    { className: 'simple-form-component start-process-form', style: { width: '100%' } },
    React.createElement('h2', null, 'Hello World'),
    React.createElement('p', null, `This is a simple form component for task: ${taskId}`),
    React.createElement(
      'div',
      { className: 'form-group' },
      React.createElement('label', { htmlFor: 'initiator' }, React.createElement('strong', null, 'Initiator:')),
      React.createElement('input', {
        type: 'text',
        id: 'initiator',
        name: 'initiator',
        value: localData.initiator || '',
        onChange: handleChange,
        placeholder: 'Enter initiator name',
        className: 'form-input',
        readOnly: true,
        style: { ...inputStyle, cursor: 'not-allowed', opacity: 0.7 }
      }),
      React.createElement('small', null, 'Used to identify the process initiator')
    ),
    React.createElement(
      'div',
      { className: 'form-group' },
      React.createElement('label', { htmlFor: 'message' }, React.createElement('strong', null, 'Message:')),
      React.createElement('textarea', {
        id: 'message',
        name: 'message',
        value: localData.message || '',
        onChange: handleChange,
        placeholder: 'Enter your message',
        rows: '4',
        className: 'form-input',
        style: inputStyle
      })
    ),
    React.createElement(
      'div',
      { className: 'form-info' },
      React.createElement('p', null, React.createElement('strong', null, 'Current Form Data:')),
      React.createElement('pre', null, JSON.stringify(localData, null, 2))
    )
  )
}

export default DynamicComponent
