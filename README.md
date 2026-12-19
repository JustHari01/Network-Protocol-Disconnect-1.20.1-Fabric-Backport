# Network Protocol Disconnect (UNOFFICIAL)

Fabric 1.20.1 backport of [Network Protocol Disconnect](https://github.com/Mobilelize/Network-Protocol-Disconnect) by Mobilelize.

The client logs exceptions from scheduled play packet handlers without escalating them to a crash. Other packet listeners retain vanilla behavior. Connection errors and malformed packets rejected before the handler can still disconnect the client. Continuing after a failed packet can leave the client in an inconsistent state. Use trusted servers.

Install Fabric Loader and Fabric API for Minecraft 1.20.1 and Java 17 or newer. This is a client-only mod.

The original MIT license is included in LICENSE. This port is unofficial.

AI assistance was used for the compatibility changes and documentation.
