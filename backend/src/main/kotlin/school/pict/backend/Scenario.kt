package school.pict.backend

import kotlin.random.Random

object Scenario {
    fun defaultRound(status: RoundStatus): Round {
        val startPositions = setOf(Position(0, 0), Position(9, 9))

        val zones = listOf(
            0..1 to 0..4,
            0..1 to 5..9,
            2..3 to 0..4,
            2..3 to 5..9,
            4..5 to 0..4,
            4..5 to 5..9,
            6..7 to 0..4,
            6..7 to 5..9,
            8..9 to 0..4,
            8..9 to 5..9
        )

        val obstacles = zones.mapIndexed { i, (xRange, yRange) ->
            val freeCells = mutableListOf<Position>()
            for (x in xRange) {
                for (y in yRange) {
                    val pos = Position(x, y)
                    if (pos !in startPositions) {
                        freeCells.add(pos)
                    }
                }
            }
            val pos = freeCells[Random.nextInt(freeCells.size)]
            Obstacle("wall-${i + 1}", pos)
        }

        val ducks = zones.mapIndexed { i, (xRange, yRange) ->
            val freeCells = mutableListOf<Position>()
            for (x in xRange) {
                for (y in yRange) {
                    val pos = Position(x, y)
                    if (pos !in startPositions) {
                        freeCells.add(pos)
                    }
                }
            }
            val pos = freeCells[Random.nextInt(freeCells.size)]
            Duck("duck-${i + 1}", pos)
        }

        return Round(
            id = "round-1",
            status = status,
            activeActor = ActorId.ROBOT,
            turnNumber = 1,
            moveLimitPerTurn = 5,
            ducksTotal = ducks.size,
            ducksLeft = ducks.size,
            score = Score(0, 0),
            field = Field(
                width = 10,
                height = 10,
                obstacles = obstacles,
                ducks = ducks
            ),
            actors = mapOf(
                ActorId.ROBOT to ActorState(ActorId.ROBOT, Position(0, 0), Direction.E, 0, null),
                ActorId.AGENT to ActorState(ActorId.AGENT, Position(9, 9), Direction.W, 0, null)
            )
        )
    }
}
