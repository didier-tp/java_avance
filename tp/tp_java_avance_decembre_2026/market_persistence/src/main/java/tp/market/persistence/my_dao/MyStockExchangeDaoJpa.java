package tp.market.persistence.my_dao;

import tp.market.persistence.entity.StockEntity;
import tp.market.persistence.generic.GenericDaoJpa;
import tp.market.persistence.jpa.MyJpaUtil;
import tp.market.persistence.my_entity.MyStockEntity;
import tp.market.persistence.my_entity.MyStockExchangeEntity;
import tp.market.persistence.my_entity.aggregation.MyExchangeEssential;

import java.util.List;

public class MyStockExchangeDaoJpa extends GenericDaoJpa<MyStockExchangeEntity,Long> implements MyStockExchangeDAO {

    public MyStockExchangeDaoJpa(){
        super(MyStockExchangeEntity.class);
    }

    @Override
    public List<MyStockExchangeEntity> findExchangesByStockId(String stockId) {

        //SOLUTION 1 = BIDOUILLE QUI FONCTIONNE (pas idéal)
        return (List<MyStockExchangeEntity>) MyJpaUtil.execInTransaction(entityManager -> {
           MyStockEntity stockEntity=  entityManager.find(MyStockEntity.class , stockId);
           var listeExchanges =  stockEntity.getExchanges();
           for(MyStockExchangeEntity exchange : listeExchanges){
               //boucle à vide pour remonter des tables vers la mémoire
               // les éléments de la collection en mode LAZY avant que ce soit trop tard
           }
           return listeExchanges;
        });
    }


    //plus méthodes complémentaires des futurs Tps ...
}
