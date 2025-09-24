package mx.edu.utez.asincrono.controller;


import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import mx.edu.utez.asincrono.model.Generacion;
import mx.edu.utez.asincrono.model.Nomenclatura;
import mx.edu.utez.asincrono.model.NomenclaturaDAO;
import mx.edu.utez.asincrono.model.GeneracionDAO;

import java.io.IOException;
import java.util.List;

public class NomenclaturaServlet extends HttpServlet {
    private NomenclaturaDAO dao = new NomenclaturaDAO();
    private GeneracionDAO generacionDAO = new GeneracionDAO(); // para listar generaciones en formulario
    public NomenclaturaServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        switch (accion) {
            case "nuevo":
                List<Generacion> generaciones = generacionDAO.listar();
                request.setAttribute("generaciones", generaciones);
                request.getRequestDispatcher("formularioNomenclatura.jsp").forward(request, response);
                break;

            case "editar":
                int idEditar = Integer.parseInt(request.getParameter("id"));
                Nomenclatura n = dao.obtenerPorId(idEditar);
                request.setAttribute("nomenclatura", n);
                request.setAttribute("generaciones", generacionDAO.listar());
                request.getRequestDispatcher("formularioNomenclatura.jsp").forward(request, response);
                break;

            case "eliminar":
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(idEliminar);
                response.sendRedirect("NomenclaturaServlet?accion=listar");
                break;

            default: // listar
                List<Nomenclatura> lista = dao.listar();
                request.setAttribute("nomenclaturas", lista);
                request.getRequestDispatcher("listaNomenclaturas.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        int idGeneracion = Integer.parseInt(request.getParameter("id_generacion"));
        int valor = Integer.parseInt(request.getParameter("valor"));
        String nomenclaturaVal = request.getParameter("nomenclatura");

        if (id == null || id.isEmpty()) {
            dao.insertar(new Nomenclatura(idGeneracion, valor, nomenclaturaVal));
        } else {
            dao.actualizar(new Nomenclatura(Integer.parseInt(id), idGeneracion, valor, nomenclaturaVal));
        }

        response.sendRedirect("NomenclaturaServlet?accion=listar");
    }
}
