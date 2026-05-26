// API Base URL
const API_BASE_URL = 'http://localhost:8078/api';

// Initialize app
document.addEventListener('DOMContentLoaded', () => {
    loadTeams();
    loadPlayers();
    loadTeamsForDropdowns();
    updatePoolCounts();
    
    // Form submissions
    document.getElementById('create-team-form').addEventListener('submit', createTeam);
    document.getElementById('create-player-form').addEventListener('submit', createPlayer);
    document.getElementById('assign-pool-form').addEventListener('submit', assignPool);
});

// Tab Navigation
function showTab(tabName) {
    // Hide all tabs
    document.querySelectorAll('.tab-content').forEach(tab => {
        tab.classList.remove('active');
    });
    
    // Remove active class from all buttons
    document.querySelectorAll('.tab-btn').forEach(btn => {
        btn.classList.remove('active');
    });
    
    // Show selected tab
    document.getElementById(`${tabName}-tab`).classList.add('active');
    event.target.classList.add('active');
    
    // Load data for the tab
    if (tabName === 'teams') {
        loadTeams();
    } else if (tabName === 'players') {
        loadPlayers();
    } else if (tabName === 'pools') {
        updatePoolCounts();
    } else if (tabName === 'promoted') {
        loadPromotedTeams();
    }
}

// Toast Notification
function showToast(message, type = 'success') {
    const toast = document.getElementById('toast');
    toast.textContent = message;
    toast.className = `toast ${type} show`;
    
    setTimeout(() => {
        toast.classList.remove('show');
    }, 3000);
}

// ==================== TEAMS ====================

// Create Team
async function createTeam(e) {
    e.preventDefault();
    
    const teamData = {
        teamName: document.getElementById('team-name').value,
        instituteName: document.getElementById('team-institute').value,
        captain: document.getElementById('team-captain').value,
        viceCaptain: document.getElementById('team-vice-captain').value
    };
    
    try {
        const response = await fetch(`${API_BASE_URL}/teams`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(teamData)
        });
        
        if (response.ok) {
            const team = await response.json();
            showToast(`Team "${team.teamName}" created successfully!`, 'success');
            document.getElementById('create-team-form').reset();
            loadTeams();
            loadTeamsForDropdowns();
        } else {
            const error = await response.text();
            showToast(`Error: ${error}`, 'error');
        }
    } catch (error) {
        showToast('Failed to create team. Please try again.', 'error');
        console.error('Error:', error);
    }
}

// Load All Teams
async function loadTeams() {
    try {
        const response = await fetch(`${API_BASE_URL}/teams`);
        const teams = await response.json();
        
        const teamsList = document.getElementById('teams-list');
        
        if (teams.length === 0) {
            teamsList.innerHTML = '<div class="empty-state"><h3>No teams yet</h3><p>Create your first team to get started!</p></div>';
            return;
        }
        
        teamsList.innerHTML = teams.map(team => `
            <div class="card">
                <div class="card-header">
                    <h3 class="card-title">${team.teamName}</h3>
                    <span class="card-badge">${team.instituteName}</span>
                </div>
                <div class="card-body">
                    <div class="card-info">
                        <span>Captain:</span>
                        <strong>${team.captain}</strong>
                    </div>
                    <div class="card-info">
                        <span>Vice Captain:</span>
                        <strong>${team.viceCaptain}</strong>
                    </div>
                    <div class="card-info">
                        <span>Pool:</span>
                        <strong>${team.poolNumber || 'Not Assigned'}</strong>
                    </div>
                    <div class="card-info">
                        <span>Status:</span>
                        <strong>${team.promoted ? '<span class="promoted-badge">Promoted</span>' : 'Active'}</strong>
                    </div>
                </div>
                <div class="card-actions">
                    <button class="btn btn-success" onclick="viewTeamPlayers(${team.id})">View Players</button>
                    ${!team.promoted ? `<button class="btn btn-warning" onclick="promoteTeam(${team.id})">Promote</button>` : ''}
                    <button class="btn btn-danger" onclick="deleteTeam(${team.id})">Delete</button>
                </div>
            </div>
        `).join('');
    } catch (error) {
        showToast('Failed to load teams', 'error');
        console.error('Error:', error);
    }
}

// Filter Teams by Institute
async function filterTeams() {
    const institute = document.getElementById('filter-institute').value;
    
    try {
        let url = `${API_BASE_URL}/teams`;
        if (institute) {
            url = `${API_BASE_URL}/teams/institute/${institute}`;
        }
        
        const response = await fetch(url);
        const teams = await response.json();
        
        const teamsList = document.getElementById('teams-list');
        
        if (teams.length === 0) {
            teamsList.innerHTML = '<div class="empty-state"><h3>No teams found</h3></div>';
            return;
        }
        
        teamsList.innerHTML = teams.map(team => `
            <div class="card">
                <div class="card-header">
                    <h3 class="card-title">${team.teamName}</h3>
                    <span class="card-badge">${team.instituteName}</span>
                </div>
                <div class="card-body">
                    <div class="card-info">
                        <span>Captain:</span>
                        <strong>${team.captain}</strong>
                    </div>
                    <div class="card-info">
                        <span>Vice Captain:</span>
                        <strong>${team.viceCaptain}</strong>
                    </div>
                    <div class="card-info">
                        <span>Pool:</span>
                        <strong>${team.poolNumber || 'Not Assigned'}</strong>
                    </div>
                </div>
                <div class="card-actions">
                    <button class="btn btn-success" onclick="viewTeamPlayers(${team.id})">View Players</button>
                    ${!team.promoted ? `<button class="btn btn-warning" onclick="promoteTeam(${team.id})">Promote</button>` : ''}
                    <button class="btn btn-danger" onclick="deleteTeam(${team.id})">Delete</button>
                </div>
            </div>
        `).join('');
    } catch (error) {
        showToast('Failed to filter teams', 'error');
        console.error('Error:', error);
    }
}

// Delete Team
async function deleteTeam(teamId) {
    if (!confirm('Are you sure you want to delete this team?')) {
        return;
    }
    
    try {
        const response = await fetch(`${API_BASE_URL}/teams/${teamId}`, {
            method: 'DELETE'
        });
        
        if (response.ok) {
            showToast('Team deleted successfully!', 'success');
            loadTeams();
            loadTeamsForDropdowns();
        } else {
            showToast('Failed to delete team', 'error');
        }
    } catch (error) {
        showToast('Failed to delete team', 'error');
        console.error('Error:', error);
    }
}

// Promote Team
async function promoteTeam(teamId) {
    try {
        const response = await fetch(`${API_BASE_URL}/teams/${teamId}/promote`, {
            method: 'PUT'
        });
        
        if (response.ok) {
            showToast('Team promoted successfully!', 'success');
            loadTeams();
        } else {
            showToast('Failed to promote team', 'error');
        }
    } catch (error) {
        showToast('Failed to promote team', 'error');
        console.error('Error:', error);
    }
}

// Load Promoted Teams
async function loadPromotedTeams() {
    try {
        const response = await fetch(`${API_BASE_URL}/teams/promoted`);
        const teams = await response.json();
        
        const promotedList = document.getElementById('promoted-list');
        
        if (teams.length === 0) {
            promotedList.innerHTML = '<div class="empty-state"><h3>No promoted teams yet</h3></div>';
            return;
        }
        
        promotedList.innerHTML = teams.map(team => `
            <div class="card">
                <div class="card-header">
                    <h3 class="card-title">${team.teamName}</h3>
                    <span class="promoted-badge">Promoted</span>
                </div>
                <div class="card-body">
                    <div class="card-info">
                        <span>Institute:</span>
                        <strong>${team.instituteName}</strong>
                    </div>
                    <div class="card-info">
                        <span>Captain:</span>
                        <strong>${team.captain}</strong>
                    </div>
                    <div class="card-info">
                        <span>Pool:</span>
                        <strong>${team.poolNumber || 'N/A'}</strong>
                    </div>
                </div>
            </div>
        `).join('');
    } catch (error) {
        showToast('Failed to load promoted teams', 'error');
        console.error('Error:', error);
    }
}

// ==================== PLAYERS ====================

// Create Player
async function createPlayer(e) {
    e.preventDefault();
    
    const teamId = document.getElementById('player-team-id').value;
    const playerData = {
        name: document.getElementById('player-name').value,
        registrationNumber: document.getElementById('player-reg-number').value,
        year: parseInt(document.getElementById('player-year').value),
        branch: document.getElementById('player-branch').value,
        section: document.getElementById('player-section').value,
        mobileNumber: document.getElementById('player-mobile').value
    };
    
    try {
        const response = await fetch(`${API_BASE_URL}/players/team/${teamId}`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(playerData)
        });
        
        if (response.ok) {
            const player = await response.json();
            showToast(`Player "${player.name}" added successfully!`, 'success');
            document.getElementById('create-player-form').reset();
            loadPlayers();
        } else {
            const error = await response.text();
            showToast(`Error: ${error}`, 'error');
        }
    } catch (error) {
        showToast('Failed to add player. Please try again.', 'error');
        console.error('Error:', error);
    }
}

// Load All Players
async function loadPlayers() {
    try {
        const response = await fetch(`${API_BASE_URL}/players`);
        const players = await response.json();
        
        const playersList = document.getElementById('players-list');
        
        if (players.length === 0) {
            playersList.innerHTML = '<div class="empty-state"><h3>No players yet</h3><p>Add your first player to get started!</p></div>';
            return;
        }
        
        playersList.innerHTML = `
            <table>
                <thead>
                    <tr>
                        <th>Name</th>
                        <th>Reg. Number</th>
                        <th>Year</th>
                        <th>Branch</th>
                        <th>Section</th>
                        <th>Mobile</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    ${players.map(player => `
                        <tr>
                            <td>${player.name}</td>
                            <td>${player.registrationNumber}</td>
                            <td>${player.year}</td>
                            <td>${player.branch}</td>
                            <td>${player.section}</td>
                            <td>${player.mobileNumber}</td>
                            <td>
                                <button class="btn btn-danger" onclick="deletePlayer(${player.id})">Delete</button>
                            </td>
                        </tr>
                    `).join('')}
                </tbody>
            </table>
        `;
    } catch (error) {
        showToast('Failed to load players', 'error');
        console.error('Error:', error);
    }
}

// View Team Players
async function viewTeamPlayers(teamId) {
    try {
        const response = await fetch(`${API_BASE_URL}/players/team/${teamId}`);
        const players = await response.json();
        
        // Switch to players tab
        document.querySelectorAll('.tab-content').forEach(tab => tab.classList.remove('active'));
        document.querySelectorAll('.tab-btn').forEach(btn => btn.classList.remove('active'));
        document.getElementById('players-tab').classList.add('active');
        document.querySelectorAll('.tab-btn')[1].classList.add('active');
        
        const playersList = document.getElementById('players-list');
        
        if (players.length === 0) {
            playersList.innerHTML = '<div class="empty-state"><h3>No players in this team</h3></div>';
            return;
        }
        
        playersList.innerHTML = `
            <table>
                <thead>
                    <tr>
                        <th>Name</th>
                        <th>Reg. Number</th>
                        <th>Year</th>
                        <th>Branch</th>
                        <th>Section</th>
                        <th>Mobile</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    ${players.map(player => `
                        <tr>
                            <td>${player.name}</td>
                            <td>${player.registrationNumber}</td>
                            <td>${player.year}</td>
                            <td>${player.branch}</td>
                            <td>${player.section}</td>
                            <td>${player.mobileNumber}</td>
                            <td>
                                <button class="btn btn-danger" onclick="deletePlayer(${player.id})">Delete</button>
                            </td>
                        </tr>
                    `).join('')}
                </tbody>
            </table>
        `;
    } catch (error) {
        showToast('Failed to load team players', 'error');
        console.error('Error:', error);
    }
}

// Filter Players by Team
async function filterPlayers() {
    const teamId = document.getElementById('filter-team').value;
    
    try {
        let url = `${API_BASE_URL}/players`;
        if (teamId) {
            url = `${API_BASE_URL}/players/team/${teamId}`;
        }
        
        const response = await fetch(url);
        const players = await response.json();
        
        const playersList = document.getElementById('players-list');
        
        if (players.length === 0) {
            playersList.innerHTML = '<div class="empty-state"><h3>No players found</h3></div>';
            return;
        }
        
        playersList.innerHTML = `
            <table>
                <thead>
                    <tr>
                        <th>Name</th>
                        <th>Reg. Number</th>
                        <th>Year</th>
                        <th>Branch</th>
                        <th>Section</th>
                        <th>Mobile</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    ${players.map(player => `
                        <tr>
                            <td>${player.name}</td>
                            <td>${player.registrationNumber}</td>
                            <td>${player.year}</td>
                            <td>${player.branch}</td>
                            <td>${player.section}</td>
                            <td>${player.mobileNumber}</td>
                            <td>
                                <button class="btn btn-danger" onclick="deletePlayer(${player.id})">Delete</button>
                            </td>
                        </tr>
                    `).join('')}
                </tbody>
            </table>
        `;
    } catch (error) {
        showToast('Failed to filter players', 'error');
        console.error('Error:', error);
    }
}

// Delete Player
async function deletePlayer(playerId) {
    if (!confirm('Are you sure you want to delete this player?')) {
        return;
    }
    
    try {
        const response = await fetch(`${API_BASE_URL}/players/${playerId}`, {
            method: 'DELETE'
        });
        
        if (response.ok) {
            showToast('Player deleted successfully!', 'success');
            loadPlayers();
        } else {
            showToast('Failed to delete player', 'error');
        }
    } catch (error) {
        showToast('Failed to delete player', 'error');
        console.error('Error:', error);
    }
}

// ==================== POOLS ====================

// Assign Team to Pool
async function assignPool(e) {
    e.preventDefault();
    
    const teamId = document.getElementById('pool-team-id').value;
    const poolNumber = parseInt(document.getElementById('pool-number').value);
    
    try {
        const response = await fetch(`${API_BASE_URL}/teams/${teamId}/pool`, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ poolNumber })
        });
        
        if (response.ok) {
            showToast('Team assigned to pool successfully!', 'success');
            document.getElementById('assign-pool-form').reset();
            updatePoolCounts();
            loadTeams();
        } else {
            showToast('Failed to assign team to pool', 'error');
        }
    } catch (error) {
        showToast('Failed to assign team to pool', 'error');
        console.error('Error:', error);
    }
}

// Update Pool Counts
async function updatePoolCounts() {
    for (let i = 1; i <= 8; i++) {
        try {
            const response = await fetch(`${API_BASE_URL}/teams/pool/${i}`);
            const teams = await response.json();
            document.getElementById(`pool-${i}-count`).textContent = `${teams.length} teams`;
        } catch (error) {
            console.error(`Error loading pool ${i}:`, error);
        }
    }
}

// Load Pool Teams
async function loadPoolTeams(poolNumber) {
    try {
        const response = await fetch(`${API_BASE_URL}/teams/pool/${poolNumber}`);
        const teams = await response.json();
        
        const poolDetails = document.getElementById('pool-details');
        
        if (teams.length === 0) {
            poolDetails.innerHTML = `<div class="empty-state"><h3>No teams in Pool ${poolNumber}</h3></div>`;
            return;
        }
        
        poolDetails.innerHTML = `
            <h3>Pool ${poolNumber} Teams</h3>
            <div class="cards-grid">
                ${teams.map(team => `
                    <div class="card">
                        <div class="card-header">
                            <h3 class="card-title">${team.teamName}</h3>
                            <span class="card-badge">${team.instituteName}</span>
                        </div>
                        <div class="card-body">
                            <div class="card-info">
                                <span>Captain:</span>
                                <strong>${team.captain}</strong>
                            </div>
                            <div class="card-info">
                                <span>Vice Captain:</span>
                                <strong>${team.viceCaptain}</strong>
                            </div>
                        </div>
                    </div>
                `).join('')}
            </div>
        `;
    } catch (error) {
        showToast('Failed to load pool teams', 'error');
        console.error('Error:', error);
    }
}

// ==================== UTILITY ====================

// Load Teams for Dropdowns
async function loadTeamsForDropdowns() {
    try {
        const response = await fetch(`${API_BASE_URL}/teams`);
        const teams = await response.json();
        
        // Update player team dropdown
        const playerTeamSelect = document.getElementById('player-team-id');
        playerTeamSelect.innerHTML = '<option value="">Select Team</option>' + 
            teams.map(team => `<option value="${team.id}">${team.teamName} (${team.instituteName})</option>`).join('');
        
        // Update pool team dropdown
        const poolTeamSelect = document.getElementById('pool-team-id');
        poolTeamSelect.innerHTML = '<option value="">Select Team</option>' + 
            teams.map(team => `<option value="${team.id}">${team.teamName} (${team.instituteName})</option>`).join('');
        
        // Update filter team dropdown
        const filterTeamSelect = document.getElementById('filter-team');
        filterTeamSelect.innerHTML = '<option value="">All Teams</option>' + 
            teams.map(team => `<option value="${team.id}">${team.teamName}</option>`).join('');
    } catch (error) {
        console.error('Error loading teams for dropdowns:', error);
    }
}
