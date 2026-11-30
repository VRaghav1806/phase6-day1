import { useState } from 'react';

function App() {
  const [tasks, setTasks] = useState([]);
  const [input, setInput] = useState('');

  const handleAddTask = (e) => {
    e.preventDefault();
    const trimmed = input.trim();
    if (!trimmed) return;

    setTasks((prev) => [
      ...prev,
      { id: Date.now(), text: trimmed, completed: false },
    ]);
    setInput('');
  };

  const toggleTask = (id) => {
    setTasks((prev) =>
      prev.map((task) =>
        task.id === id ? { ...task, completed: !task.completed } : task
      )
    );
  };

  const completedCount = tasks.filter((task) => task.completed).length;
  const notCompletedCount = tasks.length - completedCount;

  return (
    <div>
      <h1>Todo List</h1>

      <form onSubmit={handleAddTask}>
        <input
          type="text"
          value={input}
          onChange={(e) => setInput(e.target.value)}
          placeholder="Add a task"
        />
        <button type="submit">Add</button>
      </form>

      <p>
        Completed: {completedCount} | Not Completed: {notCompletedCount}
      </p>

      <ul>
        {tasks.map((task) => (
          <li key={task.id}>
            <span
              style={{
                textDecoration: task.completed ? 'line-through' : 'none',
              }}
            >
              {task.text}
            </span>{' '}
            <button type="button" onClick={() => toggleTask(task.id)}>
              Completed
            </button>
          </li>
        ))}
      </ul>
    </div>
  );
}

export default App;
