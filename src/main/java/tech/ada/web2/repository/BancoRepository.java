package tech.ada.web2.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tech.ada.web2.entity.BancoEntity;

import java.util.List;

@Repository
public interface BancoRepository extends JpaRepository<BancoEntity, Long> {
    //Query methods
    /**
     * 1-A ação que você quer fazer (ex: find, count, delete, etc.)
     * 2-A condição (ex: ByNome, ByIdAndStatus, etc.)
     * 3-Os campos da entidade que serão usados como filtro
     * findByNomeContainingIgnoreCase -> findBy: ação, Nome: campo da entidade, Containing: condição de filtro (contém), IgnoreCase: ignorar maiúsculas e minúsculas
     */
    List<BancoEntity> findByNome(String nome);

    //Query com JPQL
    @Query("SELECT b FROM BancoEntity b WHERE b.nome = :nomeParam")
    List<BancoEntity> searchByNomeNativeJpql(@Param("nomeParam") String nome);

    //Query native
    @Query(value = "SELECT * FROM banco WHERE nome = :nomeParam", nativeQuery = true)
    List<BancoEntity> searchByNomeNative(@Param("nomeParam") String nome);


    //query com jpql
    @Query("SELECT b FROM BancoEntity b WHERE (:nomeParam IS NULL OR b.nome = :nomeParam)")
    Page<BancoEntity> searchPorNomePaginado(@Param("nomeParam") String nome, Pageable pageable);
}