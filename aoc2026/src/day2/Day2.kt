package day2

import Day

class Day2(isTest: Boolean) : Day(isTest) {

    class Waypoint{
        val waypoint = "roygbv"
        var pointer = 0;
        var distance_travelled = 0;

        fun move(to: Char) {
            if (waypoint[pointer] == to) {
                distance_travelled += waypoint.length
            } else {
                var travel = (waypoint.indexOf(to) - pointer)
                if (travel < 0) {
                    // we are moving back
                    // TODO: Reimplement as a circular buffer; this is hacky
                    travel = waypoint.length + travel;
                }
                distance_travelled += travel
                pointer = (pointer + travel) % waypoint.length
            }
        }

        fun moveDistance(distance: Int) {
            pointer = (pointer + distance) % waypoint.length;
            distance_travelled += distance;
        }

        fun distanceTo(to: Char): Int {
            if (waypoint[pointer] == to) {
                return waypoint.length
            } else {
                var travel = (waypoint.indexOf(to) - pointer)
                if (travel < 0) {
                    // we are moving back
                    // TODO: Reimplement as a circular buffer; this is hacky
                    travel = waypoint.length + travel;
                }
                return travel
            }
        }
    }

    fun part1(): Int {
        val wp = Waypoint()
        Helper2026.readString(inputFile).forEach { c -> wp.move(c) }
        return wp.distance_travelled;
    }

    fun part2(): Int {
        val wp = Waypoint()
        var input = Helper2026.readString(inputFile)

        for (i in input.indices) {
            val options = input.map { c -> wp.distanceTo(c) }
            val bestOption = options.max()
            wp.moveDistance(bestOption);
            // remove option from input
            val iof = options.indexOf(bestOption);
            input = input.removeRange(iof, iof+1)
        }

        return wp.distance_travelled;
    }
}