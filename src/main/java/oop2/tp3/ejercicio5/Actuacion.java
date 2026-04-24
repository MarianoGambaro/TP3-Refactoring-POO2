package oop2.tp3.ejercicio5;

public abstract class Actuacion{
        private String nombreEvento;
        private int numeroEspectadores;
        private float creditos;

        public Actuacion(String nombreEvento, int numeroEspectadores){
            this.nombreEvento = nombreEvento;
            this.numeroEspectadores = numeroEspectadores;
        }

        public abstract float calcularMonto();

        public float calcularCreditos(){
            creditos += Math.max(this.numeroEspectadores() - 30, 0);
            return creditos;
        }


        int numeroEspectadores(){
            return numeroEspectadores;
        }

        String nombreEvento(){
            return nombreEvento;
        }

        float creditos(){
            return creditos;
        }
}
