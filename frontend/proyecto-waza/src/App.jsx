import React from 'react';
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import { AuthProvider } from './context/AuthContext';

// importamos las vistas
import Cabecera from './components/Cabecera';
import PiePagina from './components/PiePagina';
import Home from './components/Home';
import GaleriaP from './components/GaleriaP';
import Noticias from './components/Noticias';
import Historial from './components/Historial';
import Presentaciones from './components/Presentaciones';
import InscripcionesP from './components/InscripcionesP';
import SobreIdentidades from './components/SobreIdentidades';
import LoginP from './components/LoginP';

//componentes de admin
import AdminNoticias from './components/AdminNoticias';
import Callback from './components/Callback'; 
import Canjes from './components/Canjes';
import ReportesAdmin from './components/ReportesAdmin';

function App() {
  return (
  <AuthProvider>
    <BrowserRouter>
      <div id="app">

        <Cabecera />

        <main className="main-content">
          <Routes>
            {}
            <Route path="/" element={<Home />} />

            <Route path="/noticias" element={<Noticias />} />
            <Route path="/historial" element={<Historial />} />
            <Route path="/presentaciones" element={<Presentaciones />} />
            <Route path="/inscripciones" element={<InscripcionesP />} />
            <Route path="/galeria" element={<GaleriaP />} />
            <Route path="/sobre" element={<SobreIdentidades />} />
            <Route path="/login" element={<LoginP />} />
            <Route path="/admin-noticias" element={<AdminNoticias />} />
            <Route path="/mis-entradas" element={<Canjes />} />
            
            {}
            <Route path="/admin/reportes" element={<ReportesAdmin />} />

            {}
            <Route path="/callback" element={<Callback />} />
            
            {}
            <Route path="*" element={<h2 style={{ textAlign: 'center', marginTop: '100px' }}>404 - Página no encontrada</h2>} />
          </Routes>
        </main>

        <PiePagina />

      </div>
    </BrowserRouter>
  </AuthProvider>
  );
}

export default App;