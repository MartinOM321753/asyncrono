package mx.edu.utez.asincrono.model;

public class Generacion {

        private int id;
        private int generacion;
        private String fecha_inicio;
        private String fecha_fin;


        // Constructor sin id (para inserts)
        public Generacion(int generacion, String fecha_inicio, String fecha_fin) {
            this.generacion = generacion;
            this.fecha_inicio = fecha_inicio;
            this.fecha_fin = fecha_fin;
        }

    public Generacion(int id, int generacion, String fechaInicio, String fechaFin) {
        this.id = id;
        this.generacion = generacion;
        this.fecha_inicio = fechaInicio;
        this.fecha_fin = fechaFin;
    }

    public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public int getGeneracion() {
            return generacion;
        }

        public void setGeneracion(int generacion) {
            this.generacion = generacion;
        }

        public String getFecha_inicio() {
            return fecha_inicio;
        }

        public void setFecha_inicio(String fecha_inicio) {
            this.fecha_inicio = fecha_inicio;
        }

        public String getFecha_fin() {
            return fecha_fin;
        }

        public void setFecha_fin(String fecha_fin) {
            this.fecha_fin = fecha_fin;
        }

}
