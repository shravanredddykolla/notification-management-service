package co.shravan.notification_management_service.repository;

import co.shravan.notification_management_service.types.entity.Channel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChannelRepository extends JpaRepository<Channel,Integer> {
}
