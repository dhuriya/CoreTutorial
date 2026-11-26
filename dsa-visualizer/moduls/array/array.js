// ============ STATE ============
let state = {
    array: [],
    maxValue: 100,
    isAnimating: false 
};

// ============ DOM ============
const arrayContainer = document.getElementById('array-container');
const statusEl = document.getElementById('status');

// ============ INIT ============
function init() {
    generateRandomArray(10);
}

// ============ GENERATE ============
function generateRandomArray(size) {
    state.array = [];
    for (let i = 0; i < size; i++) {
        state.array.push(Math.floor(Math.random() * 90) + 10);
    }
    render();
    setStatus(`Naya array banaya — ${size} elements.`);
}

// ============ RENDER ============
function render() {
    arrayContainer.innerHTML = "";
    if (state.array.length === 0) {
        arrayContainer.innerHTML = '<p style="color:#64748b;">Array khaali hai</p>';
        return;
    }

    const max = Math.max(...state.array, 1);

    state.array.forEach((value, index) => {
        const cell = document.createElement('div');
        cell.className = 'array-cell';
        cell.style.height = `${(value / max) * 100}%`;

        // Value + index label
        cell.innerHTML = `
            ${value}
            <span class="index-label">[${index}]</span>
        `;

        arrayContainer.appendChild(cell);
    });
}

// ============ STATUS ============
function setStatus(msg) {
    statusEl.textContent = msg;
}

// ============ EVENT LISTENERS ============
document.getElementById('randomize-btn').addEventListener('click', () => {
    const size = parseInt(document.getElementById('array-size').value) || 10;
    generateRandomArray(size);
});

document.getElementById('speed').addEventListener('input', (e) => {
    document.getElementById('speed-label').textContent = e.target.value + 'x';
});

// ============ START ============
init();
// ============ HELPER: Sleep ============
function sleep(ms) {
    return new Promise(resolve => setTimeout(resolve, ms));
}

// ============ HELPER: Speed se delay ============
function getDelay() {
    const speed = parseInt(document.getElementById('speed').value) || 5;
    // Speed 1 = slow (600ms), Speed 10 = fast (60ms)
    return 660 - (speed * 60);
}

// ============ HELPER: Cell highlight ============
function highlightCell(index, className) {
    const cells = arrayContainer.querySelectorAll('.array-cell');
    if (cells[index]) {
        cells[index].classList.add(className);
    }
}

function clearHighlights() {
    const cells = arrayContainer.querySelectorAll('.array-cell');
    cells.forEach(c => c.classList.remove('highlight', 'success', 'danger'));
}

// ============ HELPER: Buttons disable/enable ============
function setButtonsDisabled(disabled) {
    const btns = document.querySelectorAll('.btn');
    btns.forEach(b => b.disabled = disabled);
}
// ============ INSERT OPERATION ============
async function insertElement(value, index) {
    // Validation
    if (isNaN(value)) {
        setStatus('❌ Valid value daalein!');
        return;
    }

    if (state.isAnimating) return;

    // Agar index nahi diya, toh end mein daalo
    if (isNaN(index) || index === null || index === '') {
        index = state.array.length;
    }

    // Index range check
    if (index < 0 || index > state.array.length) {
        setStatus(`❌ Index 0 se ${state.array.length} ke beech hona chahiye!`);
        return;
    }

    state.isAnimating = true;
    setButtonsDisabled(true);

    const delay = getDelay();

    // Agar end mein insert hai — simple
    if (index === state.array.length) {
        setStatus(`➕ ${value} ko end mein (index ${index}) insert kar rahe hain...`);
        await sleep(delay);
        state.array.push(value);
        render();
        // Naye element ko green highlight
        await sleep(50);
        highlightCell(state.array.length - 1, 'success');
        setStatus(`✅ ${value} index ${index} pe insert ho gaya!`);
        await sleep(delay * 2);
        clearHighlights();
        state.isAnimating = false;
        setButtonsDisabled(false);
        return;
    }

    // Specific index pe insert — shift karna hoga
    setStatus(`➕ Index ${index} pe insert — ${index} se aage ke elements shift honge...`);
    await sleep(delay);

    // Right se left tak highlight — dikhate hain ki kahan shift hoga
    for (let i = state.array.length - 1; i >= index; i--) {
        highlightCell(i, 'highlight');
        setStatus(`🔄 Index ${i} ka element (${state.array[i]}) index ${i + 1} pe jayega`);
        await sleep(delay);
    }

    // Actual shift (array mein)
    state.array.splice(index, 0, value);

    // Re-render with shifted array
    render();
    clearHighlights();

    // Naya element highlight
    await sleep(50);
    highlightCell(index, 'success');
    setStatus(`✅ ${value} index ${index} pe insert ho gaya! Array shift complete.`);

    await sleep(delay * 2);
    clearHighlights();
    state.isAnimating = false;
    setButtonsDisabled(false);
}
// ============ INSERT BUTTON ============
document.getElementById('insert-btn').addEventListener('click', () => {
    const value = parseInt(document.getElementById('insert-value').value);
    const indexInput = document.getElementById('insert-index').value;
    const index = indexInput === '' ? null : parseInt(indexInput);

    insertElement(value, index);

    // Input khaali karo
    document.getElementById('insert-value').value = '';
    document.getElementById('insert-index').value = '';
});