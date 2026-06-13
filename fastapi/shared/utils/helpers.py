from datetime import datetime

def add_timestamp(data):
    data["timestamp"] = datetime.utcnow().isoformat()
    return data