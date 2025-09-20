package controller;

import dao.CarteleraDAO;
import java.util.List;
import model.Cartelera;

/**
 * Controlador de la entidad Cartelera
 * 
 * Actúa como intermediaria entre la UI y el DAO
 * Se encarga de coordinar las operaciones CRUD (crear, leer, actualizar, eliminar)
 * Aplica validaciones antes de delegar acciones
 */

public class CarteleraController {

    // Objeto de acceso a datos (DAO)
    private final CarteleraDAO dao = new CarteleraDAO();

    // Lista todas las peliculas
    public List<Cartelera> listar() {
        return dao.listar();
    }

    // Busca peliculas por nombre
    public List<Cartelera> buscarPorNombre(String patron) {
        if (patron == null) {
            patron = "";
        }

        return patron.isBlank() ? dao.listar() : dao.buscarPorNombre(patron);
    }

    /**
     * Crea una nueva pelócula en la cartelera. 
     * @param titulo
     * @param director
     * @param anio
     * @param duracion
     * @param genero
     * @return 
     */
    public String crear(String titulo, String director, Integer anio, int duracion, String genero) {
        
        // Valida el año recibido. 
        // Si la validación falla, el método "validar" devuelve un mensaje de error. 
        String v = validar(anio);
        if (v != null) {
            return v;
        }

        // Si la validación fue correcta, se intenta crear la película
        return dao.crear(new Cartelera(titulo, director, anio, duracion, genero))
                ? "Pelicula creada."
                : "No se pudo crear la Pelicula.";
    }

    /**
     * Actualiza una película existente en la cartelera.
     * @param id
     * @param titulo
     * @param director
     * @param anio
     * @param duracion
     * @param genero
     * @return 
     */
    public String actualizar(Integer id, String titulo, String director, Integer anio, int duracion, String genero) {
 
        // Verifica que se haya seleccionado un registro válido
        if (id == null) {
            return "Debe seleccionar un contacto.";
        }

        // Valida los datos nuevos
        String v = validar(anio);
        if (v != null) {
            return v;
        }

        // Intenta actualuzar la película en la base de datos usando el DAO
        // Crea un nuevo objeto Cartelera con los datos actualizados
        return dao.actualizar(new Cartelera(id, titulo, director, anio, duracion, genero))
                ? "Contacto actualizado."
                : "No se pudo actualizar (verifique el ID).";
    }

    // Elimina pelicula a partir de su ID
    public String eliminar(Integer id) {

        // Verifica que se haya seleccionado un registro válido (ID no puede ser NULL)
        if (id == null) {
            return "Debe seleccionar una pelicula.";
        }

        // Intenta eliminar la película en la base de datos usando el DAO. 
        return dao.eliminar(id) 
                ? "Pelicula ha sido eliminada." 
                : "No se pudo eliminar.";
    }

    // Valida que el año ingresado sea correcto
    private String validar(Integer anio) {
        
        // Verifica que el año no sea nulo. No puede ser null
        if (anio == null) {
            return "El año es obligatorio.";
        }
        
        // Verifica que el año sea positivo
        // Devuelve error si es menor o igual a cero
        if (anio <= 0) {
            return "El año debe ser positivo.";
        }
        
        // Si pasa todas las validaciones, retorna null
        return null;
    }
}
