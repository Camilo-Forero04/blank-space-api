@Repository
public interface ProductoVarianteRepository extends JpaRepository<ProductoVariante, Long> {

    boolean existsByProducto_IdProductoAndColorIdAndTallaId(Long productoId, Long colorId, Long tallaId);

    List<ProductoVariante> findByProducto_IdProducto(Long productoId);
}