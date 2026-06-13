behavior_score, detect_heat
def behavior_score(data):
    score = (
        data["activity"] * 2 +
        data["movement_calc"] * 3 +
        abs(data["imu"]["gyroscope"]["x"]) * 2 +
        (data["temperature"] - 38)
    )
    return round(score, 2)


def detect_heat(data):
    score = 0

    if data["activity"] > 1.2:
        score += 2

    if data["movement_calc"] > 0.7:
        score += 2

    if data["temperature"] > 39:
        score += 1

    return score >= 4