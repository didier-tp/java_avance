package tp.market.persistence.my_dao;

import tp.market.persistence.entity.StockEntity;
import tp.market.persistence.generic.GenericDaoJpa;
import tp.market.persistence.jpa.MyJpaUtil;
import tp.market.persistence.my_entity.MyStockEntity;
import tp.market.persistence.my_entity.MyStockExchangeEntity;

import java.util.List;

public class MyStockDaoJpa extends GenericDaoJpa<MyStockEntity,String> implements MyStockDAO {

    public MyStockDaoJpa(){
        super(MyStockEntity.class);
    }

    //plus méthodes complémentaires des futurs Tps ...
    public MyStockEntity findWithExchangesByStockId(String stockId) {

        /*
        return (MyStockEntity) MyJpaUtil.execInTransaction(entityManager ->
                entityManager.createQuery("SELECT s FROM MyStockEntity s LEFT JOIN FETCH s.exchanges WHERE s.symbol = :sId",MyStockEntity.class)
                        .setParameter("sId",stockId)
                        .getSingleResult()
        );*/

        return (MyStockEntity) MyJpaUtil.execInTransaction(entityManager ->
                entityManager.createQuery("SELECT s FROM MyStockEntity s WHERE s.symbol = :sId",MyStockEntity.class)
                        .setParameter("sId",stockId)
                        .setHint("javax.persistence.fetchgraph",entityManager.getEntityGraph("entity-graph-stock-exchanges"))
                        .getSingleResult()
        );


    }
}
