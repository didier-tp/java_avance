package tp.market.persistence.my_dao;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import tp.market.core.model.Stock;
import tp.market.persistence.entity.StockEntity;
import tp.market.persistence.jpa.MyJpaUtil;
import tp.market.persistence.my_entity.MyStockEntity;
import tp.market.persistence.my_util.MyDatabaseUtil;
import tp.market.persistence.util.DatabaseUtil;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@Slf4j
public class TestMyStockDAO {

    private static MyStockDAO stockDAO;

    @BeforeAll
    public static void initStockDao(){
        MyJpaUtil.setHbm2ddlAuto(true);
        stockDAO=new MyStockDaoJpa();
        MyDatabaseUtil.reInitDataSet(stockDAO); //reinit database content with cac40 stocks
    }

    @Test
    public void testFindAllStock(){
        //à coder en TP
        log.info("testFindAllStock");
        //Assertions.assertTrue(2+2==4);
        assertTrue(2+2==4);
        //appeler .findAll() sur le dao
        //pas Stock ni StockEntity mais MyStockEntity
        List<MyStockEntity> listeActionsCac40= stockDAO.findAll();
        //afficher le résultat via log.info()
        log.info("listeActionsCac40="+listeActionsCac40);
        //vérifier via assertTrue(...) que la taille de la liste est au moins égale à 40 (taille de ce qui est initialisé par  MyDatabaseUtil.reInitDataSet(...))
        assertTrue(listeActionsCac40.size()>=40);
    }

    @Test
    public void testCrudStock(){
        //à coder en TP
        log.info("testCrudStock");
        //ajouter une nouvelle action (stock)
        MyStockEntity a1 = new MyStockEntity("my company" , "a1.pa" , "fr1234567" , 55.55 , 123L);
        stockDAO.saveNew(a1);
        //relire et vérifier l'ajout
        MyStockEntity a1ReluApresInsertion = stockDAO.findById("a1.pa");
        log.info("a1ReluApresInsertion="+a1ReluApresInsertion);
        assertNotNull(a1ReluApresInsertion);
        assertEquals(55.55, a1ReluApresInsertion.getCurrentQuote(),0.000001);
        //modifier certaines valeurs
        a1.setCurrentQuote(88.88);
        stockDAO.update(a1);
        //relire et vérifier les mises à jour
        MyStockEntity a1ReluApresModif = stockDAO.findById("a1.pa");
        log.info("a1ReluApresModif="+a1ReluApresModif);
        assertEquals(88.88, a1ReluApresModif.getCurrentQuote(),0.000001);

        //supprimer l'action
        stockDAO.deleteById("a1.pa");
        //vérifier la suppression
        MyStockEntity a1ReluApresSuppression = stockDAO.findById("a1.pa");
        assertNull(a1ReluApresSuppression);

    }


}
