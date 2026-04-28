import { BrowserRouter, Routes, Route } from 'react-router-dom';
import { NewsProvider } from './context/NewsContext';
import { BookmarkProvider } from './context/BookmarkContext';
import HomePage from './pages/HomePage';
import DetailPage from './pages/DetailPage';
import BookmarkPage from './pages/BookmarkPage';
import './App.css';

export default function App() {
  return (
    <BrowserRouter>
      <NewsProvider>
        <BookmarkProvider>
          <Routes>
            <Route path="/" element={<HomePage />} />
            <Route path="/news/:id" element={<DetailPage />} />
            <Route path="/bookmarks" element={<BookmarkPage />} />
          </Routes>
        </BookmarkProvider>
      </NewsProvider>
    </BrowserRouter>
  );
}
