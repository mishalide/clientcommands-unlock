# clientcommands-unlock

![Minecraft](https://img.shields.io/badge/Minecraft-26.3-62B47A?logo=minecraft&logoColor=white)
![Fabric](https://img.shields.io/badge/Fabric-mod-DBD0B4)
![Requires clientcommands](https://img.shields.io/badge/requires-clientcommands%202.16.4%2B-blue)
![GitHub release](https://img.shields.io/github/v/release/mishalide/clientcommands-unlock)


A small Fabric addon for [clientcommands](https://github.com/Earthcomputer/clientcommands) that removes the server opt-in requirement added in clientcommands 2.15.

Normally these commands only work if the server has clientcommands installed or you're opped:

- `/cfindblock`
- `/careastats`
- `/cfind`
- `/cfindbiome`
- `/cglow entities`
- `/cgetdata entity`
- `/cghostblock`

With this addon installed, they work on any server.

## How it works

It's just a single Mixin that cancels `ClientCommandHelper.requirePrivileges()`, as suggested by earthcomputer in the source! 

## Requirements

The addon only works with Minecraft 26.3 and clientcommands 2.16.4 or newer (I only tested it for those versions at least)


## Installation

1. Install [clientcommands](https://modrinth.com/mod/client-commands) and [Fabric API](https://modrinth.com/mod/fabric-api) as usual.
2. Download the jar from releases and put it in your mods folder next to clientcommands.

This addon doesn't include clientcommands!!!! You need both.

Many servers count x-ray, entity finding and ghost-block flight as cheating, and some servers can detect clientcommands through the `clientcommands:command_execution` channel. Not my fault if you get banned!

Support the original mod [here](https://github.com/Earthcomputer/clientcommands).

## License
LGPL-3.0-or-later

## AI Usage

This mod was written with help from Claude (Anthropic). I reviewed the code and tested it in-game. This page is written by yours truly.

![Made with Claude](https://img.shields.io/badge/made%20with-Claude-D97757?logo=claude&logoColor=white)
