# Mocap Plus - Sable

Keeps actors on moving [Sable](https://modrinth.com/mod/sable) structures. The structure moves like it did while recording, and actors stay at the same place on it. If it doesn't exist anymore, they play where they were recorded.

If only actors should be played, disable `replay_structures` in the settings of Mocap Plus (in the menu, or `/mocap settings addons sable replay_structures false`). They still keep their place on it, wherever it is. It can also be different for each recording, with the modifier `addon_setting`.

Needs [Mocap Plus](https://modrinth.com/mod/mocap-plus) 1.5.4 or newer. Only needed on the server.

## Building

Put the Mocap Plus and Sable jars in `libs/fabric` and `libs/neoforge`, the jars from inside of Sable in `libs/fabric` and `libs/nested-neoforge` and run `gradlew build`.
