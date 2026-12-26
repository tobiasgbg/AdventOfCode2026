import spock.lang.Specification

class Day1Specification extends Specification {

    private static final String EXAMPLE_INPUT =
            "57 57 55 57 76 78 57 45 43 78 43 76 43 78 57 45 57 76 43 43 76"

    def "should multiply the three most common IDs for example input"() {
        when: "we analyze the example list of container IDs"
        def result = DustyShed.multiplyTopThreeIds(EXAMPLE_INPUT)

        then: "multiplying 76, 57, and 43 should give 186276"
        result == 186276L
    }

    def "should identify the three most common IDs for example input"() {
        given: "the parsed example IDs"
        def ids = [57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76]

        when: "we find the three most common IDs"
        def topThree = DustyShed.findTopThreeIds(ids)

        then: "the three most common IDs should be 76, 57, and 43"
        topThree.size() == 3
        topThree as Set == [76, 57, 43] as Set
    }

    def "should count frequencies of each ID in example input"() {
        given: "the parsed example IDs"
        def ids = [57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76]

        when: "we count how often each ID appears"
        def frequencies = DustyShed.countFrequencies(ids)

        then: "the counts should match the example list"
        frequencies == [57: 6, 43: 5, 76: 4, 78: 3, 45: 2, 55: 1]
    }

    def "should parse space-separated IDs"() {
        given: "a space-separated list of IDs"
        def input = "57 57 55 76"

        when: "we parse the IDs"
        def ids = DustyShed.parseIds(input)

        then: "we should get the integer list in order"
        ids == [57, 57, 55, 76]
    }

    def "should parse IDs separated by newlines and extra whitespace"() {
        given: "IDs formatted across multiple lines with extra spaces"
        def input = "  57   43 \n 76\r\n  55  "

        when: "we parse the IDs"
        def ids = DustyShed.parseIds(input)

        then: "all IDs should be parsed cleanly"
        ids == [57, 43, 76, 55]
    }

    def "should multiply all three IDs when there are exactly three unique IDs"() {
        given: "a minimal input with three unique IDs"
        def input = "2 3 5"

        when: "we calculate the product of the top three IDs"
        def result = DustyShed.multiplyTopThreeIds(input)

        then: "the product should be 30"
        result == 30L
    }

    def "should handle large IDs without integer overflow"() {
        given: "large container IDs whose product exceeds 32-bit int"
        def input = "10000 10000 20000 20000 30000 30000 1"

        when: "we calculate the product of the top three IDs"
        def result = DustyShed.multiplyTopThreeIds(input)

        then: "the product should be computed accurately as a long"
        result == 6_000_000_000_000L
    }
}
