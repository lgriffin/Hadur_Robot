<#
.SYNOPSIS
  Drive hadur117.Manual by hand against one opponent and record the battle (docs/manual-play.md).
.EXAMPLE
  .\manual\play.ps1 -Opponent abc.Shadow_3.83c
  .\manual\play.ps1 -Opponent C:\jars\some.Bot_1.0.jar -Rounds 20 -Tps 15
  .\manual\play.ps1 -Opponent abc.Shadow_3.83c -Pilot -Fire
.NOTES
  Build first, from the repo root:  mvn -pl manual -am package -DskipTests
#>
param(
    [Parameter(Mandatory = $true)][string]$Opponent,
    [string]$Jars = "hadur-bench/opponents",
    [int]$Rounds = 10,
    [int]$Tps = 20,
    [string]$Out = "",
    [switch]$Pilot,
    [switch]$Fire,
    [switch]$Blind
)
$ErrorActionPreference = "Stop"
$root = Split-Path -Parent (Split-Path -Parent $MyInvocation.MyCommand.Path)
Set-Location $root
$cp = ((Get-Content manual/target/classpath.txt -Raw).Trim()) + ";manual/target/classes"
$flags = @(
    "--add-opens=java.base/sun.net.www.protocol.jar=ALL-UNNAMED",
    "--add-opens=java.base/java.lang=ALL-UNNAMED",
    "--add-opens=java.base/java.util=ALL-UNNAMED",
    "--add-opens=java.base/java.net=ALL-UNNAMED",
    "--add-opens=java.desktop/sun.awt=ALL-UNNAMED",
    "-Djava.security.manager=allow")
$args2 = @("--opponent", $Opponent, "--jars", $Jars, "--rounds", $Rounds, "--tps", $Tps)
if ($Out) { $args2 += @("--out", $Out) }
if ($Pilot) { $args2 += @("--pilot", "true") }
if ($Fire) { $args2 += @("--fire", "true") }
if ($Blind) { $args2 += @("--blind", "true") }
& java @flags -cp $cp hadur117.manual.ManualPlay @args2
