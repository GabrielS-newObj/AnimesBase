# AnimesBase
Register your animes and studios

1 - Update <<container_name>> and <<MYSQL_ROOT_PASSWORD>> from **docker-compose.yml** as needed

2 - In your project terminal: **docker-compose up**

**Must install *Docker* <https://www.docker.com/products/docker-desktop/> 

3 - Execute the **sql/schema.sql** script in your MySql instance

4 - Update credentials at **src/main/java/dataBase/MysqlConnection.java** for match with your **docker-compose.yml up** 

5 - Install the Maven dependencies and start the **src/main/java/aMain/CompositionInterface.java** class

6 - Enjoy the application!

Example of a list filled:

![Created List](src/assets/tableFiels.png)

## Note:

Use **src/test/java/AConnectivityTests/ATests.java** to check the connection from **MysqlConnection** class