package mx.edu.utez.asincrono.controller;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import mx.edu.utez.asincrono.model.GeneracionDAO;
import mx.edu.utez.asincrono.model.Generacion;


import java.io.IOException;
import java.util.List;

public class GeneracionServlet extends HttpServlet {
    GeneracionDAO dao = new GeneracionDAO();

        public GeneracionServlet() {
            super();
        }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        switch (accion) {
            case "nuevo":
                request.getRequestDispatcher("formularioGeneracion.jsp").forward(request, response);
                break;

            case "editar":
                int idEditar = Integer.parseInt(request.getParameter("id"));
                Generacion g = dao.obtenerPorId(idEditar);
                request.setAttribute("generacion", g);
                request.getRequestDispatcher("formularioGeneracion.jsp").forward(request, response);
                break;

            case "eliminar":
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(idEliminar);
                response.sendRedirect("GeneracionServlet?accion=listar");
                break;

            default: // listar
                List<Generacion> lista = dao.listar();
                request.setAttribute("generaciones", lista);
                request.getRequestDispatcher("listaGeneraciones.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        int generacionVal = Integer.parseInt(request.getParameter("generacion"));
        String fechaInicio = request.getParameter("fecha_inicio");
        String fechaFin = request.getParameter("fecha_fin");

        if (id == null || id.isEmpty()) {
            dao.insertar(new Generacion(generacionVal, fechaInicio, fechaFin));
        } else {
            dao.actualizar(new Generacion(Integer.parseInt(id), generacionVal, fechaInicio, fechaFin));
        }

        response.sendRedirect("GeneracionServlet?accion=listar");
    }
}
