
```
Repository method called
        ↓
EntityManager (proxy)
        ↓
TransactionManager
        ↓
EntityManagerFactory
        ↓
JPA Provider (Hibernate / EclipseLink)
        ↓
DataSource
        ↓
Database
```

## DataSource
we connect to database using obe bean that is datasource bean. it takes properties from application.properties

## LocalContainerEntityManagerFactoryBean
This is the most important piece.
### What it does
It builds an EntityManagerFactory, which: <br>
Knows which entities exist <br>
Knows which JPA provider to use <br>
Knows how to talk to the DB <br>

### Why it’s a Factory
Because:
EntityManager is not thread-safe <br>
EntityManagerFactory is thread-safe <br>
You create many EMs from one EMF

### TransactionManager
“Who starts / commits / rolls back?”
JpaTransactionManager

What it manages <br>
    * Opens EntityManager <br>
    * Binds it to the thread <br>
    * Commits or rolls back

Used by
*@Transactional*

