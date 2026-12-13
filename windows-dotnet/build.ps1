# Compila la versión .NET (Windows) y genera el .exe autocontenido.
# Uso (PowerShell, desde la raíz del proyecto):
#   powershell -ExecutionPolicy Bypass -File windows-dotnet\build.ps1
$ErrorActionPreference = "Stop"
Set-Location (Join-Path $PSScriptRoot "..")
dotnet publish windows-dotnet/PaginasAmarillasMajadahonda.csproj `
  -c Release -r win-x64 --self-contained true `
  -p:PublishSingleFile=true `
  -o windows-dotnet\publish
Write-Host "OK: windows-dotnet\publish\PaginasAmarillasAyuntamientoMajadahonda.exe"
Write-Host "Prueba: .\windows-dotnet\publish\PaginasAmarillasAyuntamientoMajadahonda.exe --buscar alcaldesa"
