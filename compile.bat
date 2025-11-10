@echo off
cd /d "d:\trabajos de clase 2\visual studio code\aplicacion de funcionarios"
if not exist bin mkdir bin
javac -d bin view\FuncionarioView.java dao\FuncionarioDao.java util\Conexion.java model\Funcionario.java
if %errorlevel% equ 0 (
    echo.
    echo === Compilacion exitosa ===
    echo.
    java -cp bin view.FuncionarioView
) else (
    echo.
    echo === Error en compilacion ===
    echo.
    pause
)
