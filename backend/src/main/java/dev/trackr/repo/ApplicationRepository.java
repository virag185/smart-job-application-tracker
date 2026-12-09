package dev.trackr.repo;
import dev.trackr.model.*; import org.springframework.data.domain.*; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param;
public interface ApplicationRepository extends JpaRepository<JobApplication,Long>{
 @Query("select a from JobApplication a where a.user.id=:uid and (:status is null or a.status=:status) and (:q='' or lower(a.company) like lower(concat('%',:q,'%')) or lower(a.position) like lower(concat('%',:q,'%')) or lower(coalesce(a.location,'')) like lower(concat('%',:q,'%')))")
 Page<JobApplication> search(@Param("uid") Long uid,@Param("status") ApplicationStatus status,@Param("q") String q,Pageable pageable);
 @Query("select count(a) from JobApplication a where a.user.id=:uid and a.status=:status") long countByStatus(@Param("uid") Long uid,@Param("status") ApplicationStatus status);
}
