function StartFormComponent({ onDataChange, formData, processDefinitionId }) {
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
    React.createElement('h2', null, 'Start Process'),
    React.createElement('p', null, `Start a new instance of process definition: ${processDefinitionId}`),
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
    )
  )
}

export default StartFormComponent
