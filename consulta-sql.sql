-- Obtener los nombres de los clientes que tienen inscrito algún producto disponible
-- solo en las sucursales que visitan.

SELECT DISTINCT c.nombre, c.apellidos
FROM Cliente c
JOIN Inscripcion i ON c.id = i.idCliente
WHERE NOT EXISTS (
    -- Validamos que NO EXISTA una sucursal donde el producto inscrito esté disponible...
    SELECT d.idSucursal
    FROM Disponibilidad d
    WHERE d.idProducto = i.idProducto
    AND NOT EXISTS (
        -- ...que el cliente NO haya visitado.
        SELECT 1
        FROM Visitan v
        WHERE v.idSucursal = d.idSucursal AND v.idCliente = c.id
    )
);
