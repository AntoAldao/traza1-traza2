package org.example.repository;

import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryRepository<T> {

    protected final Map<Long, T> data = new ConcurrentHashMap<>(); // esto previene problemas de concurrencia
    protected final AtomicLong idGenerator = new AtomicLong(); // genera ids únicos


    public T save(T entity) {
        long id = idGenerator.incrementAndGet();
        try {
            // Busca el método setId(Long) y le asigna el nuevo ID
            var setIdMethod = entity.getClass().getMethod("setId", Long.class); // obtiene el método setId de la clase de la entidad
            setIdMethod.invoke(entity, id); // le asigna el id generado a la entidad

            System.out.println(entity.getClass().getName() + " id: " + id);
        } catch (Exception e) {
            System.err.println("Error al asignar el  ID a la entidad: " + entity.getClass().getName()
                    + " " +e.getMessage());
        }

        data.put(id, entity);
        return entity;
    }

    // buscar por id
    public Optional<T> findById(Long id) {
        return Optional.ofNullable(data.get(id)); // devuelve un Optional que puede contener la entidad o estar vacío si no se encuentra
    }


    public List<T> findAll() {
        return new ArrayList<>(data.values()); // devuelve una lista con todas las entidades almacenadas
    }


    public Optional<T> genericUpdate(Long id, T updatedEntity) { // actualiza una entidad por su ID
        if (!data.containsKey(id)) {
            return Optional.empty();
        }
        try {
            var setIdMethod = updatedEntity.getClass().getMethod("setId", Long.class);
            setIdMethod.invoke(updatedEntity, id); //

            data.put(id, updatedEntity); // actualiza la entidad
            return Optional.of(updatedEntity);
        } catch (Exception e) {
            System.err.println("Error al actualizar la entidad con ID " + id + " de la clase " + updatedEntity.getClass().getName()
                    + ": " + e.getMessage());
            return Optional.empty();
        }
    }


    public Optional<T> genericDelete(Long id) { // elimina una entidad por su ID
        if (!data.containsKey(id)) {
            return Optional.empty();
        }
        return Optional.ofNullable(data.remove(id));
    }


    public List<T> genericFindByField(String fieldName, Object value) { // busca entidades por un campo específico usando reflexión
        var results = new ArrayList<T>();
        for (T entity : data.values()) {
            try {
                var method = entity.getClass().getMethod("get" + capitalize(fieldName));
                var fieldValue = method.invoke(entity);
                if (Objects.equals(fieldValue, value)) { // compara los valores si es igual al valor buscado
                    results.add(entity);
                }
            } catch (Exception e) {
                System.err.println("Error al buscar por  el campo '" + fieldName + "': " + e.getMessage());
            }
        }
        return results;
    }

    private String capitalize(String str) { // para convertir la primera letra en mayúscula
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}
