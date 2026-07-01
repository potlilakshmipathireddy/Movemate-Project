import React, { useState } from 'react';
import Login from './login';
import Register from './register';
import Dashboard from './Dashboard';

function Authentication() {
  const [isLogin, setIsLogin] = useState(true);

  return (
    <div>
      {isLogin 
        ? <Login switchToRegister={() => setIsLogin(false)} />
        : <Register switchToLogin={() => setIsLogin(true)} />
      }
    </div>
  );
}

export default Authentication;