# Execução manual, se você quiser testar fora do NetBeans

## Compilar pelo terminal

No PowerShell, dentro da pasta do projeto:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
Get-ChildItem -Recurse -Filter *.java src\main\java | ForEach-Object { $_.FullName } | Set-Content sources.txt
& "C:\Program Files\Apache NetBeans\jdk\bin\javac.exe" --release 21 -d out @sources.txt
& "C:\Program Files\Apache NetBeans\jdk\bin\java.exe" -cp out ds131.pedro.snakegame.SnakeGameApplication
```
