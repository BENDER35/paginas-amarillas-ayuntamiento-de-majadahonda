# Ejecuta la versión .NET en modo desarrollo (sin publicar el .exe).
# Uso:  powershell -ExecutionPolicy Bypass -File windows-dotnet\run.ps1 --buscar "policía local"
$ErrorActionPreference = "Stop"
Set-Location (Join-Path $PSScriptRoot "..")
dotnet run --project windows-dotnet -- @args
