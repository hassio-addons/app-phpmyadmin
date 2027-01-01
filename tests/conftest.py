"""What phpMyAdmin needs to start."""

import pytest
from pytest_homeassistant_app import Supervisor


@pytest.fixture(autouse=True)
async def mysql(supervisor: Supervisor) -> None:
    """It manages the database of the MariaDB app."""
    await supervisor.start_service("mysql")
