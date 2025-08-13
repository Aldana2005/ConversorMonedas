package ConversorMonedas;

import com.google.gson.Gson;

class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }
}

class Ejemplojson {
    public static void main(String[] args) {
        Persona persona = new Persona("Juan", 30);
        Gson gson = new Gson();

        String json = gson.toJson(persona);
        System.out.println("JSON generado: " + json);

        Persona personaDeserializada = gson.fromJson(json, Persona.class);
        System.out.println("Nombre deserializado: " + personaDeserializada.getNombre());
    }
}
