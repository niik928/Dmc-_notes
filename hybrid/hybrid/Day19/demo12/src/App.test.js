import { render, screen } from '@testing-library/react';
import App from './App';

test('TEST No 1', () => {
  render(<App />);
  const linkElement = screen.getByText(/learn react/i);
  expect(linkElement).toBeInTheDocument();
});
