import { BrowserRouter, Link, Route, Routes, useNavigate } from 'react-router-dom';
import { Cart, Home, Orders, Payment, ProductDetail, Search, SignIn } from './screens';

function Header() {
  return (
    <nav>
      <Link to="/">Home</Link>
      <Link to="/search">Search</Link>
      <Link to="/cart">Cart</Link>
      <Link to="/orders">Orders</Link>
    </nav>
  );
}

function CheckoutButton() {
  const navigate = useNavigate();
  return <button onClick={() => navigate('/payment')}>Checkout</button>;
}

export default function App() {
  return (
    <BrowserRouter>
      <Header />
      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/sign-in" element={<SignIn />} />
        <Route path="/search" element={<Search />} />
        <Route path="/product/:id" element={<ProductDetail />} />
        <Route path="/cart" element={<><Cart /><CheckoutButton /></>} />
        <Route path="/payment" element={<Payment />} />
        <Route path="/orders" element={<Orders />} />
      </Routes>
    </BrowserRouter>
  );
}
