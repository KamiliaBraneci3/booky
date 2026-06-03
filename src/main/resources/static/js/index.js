
(()=>{
    let page = localStorage.getItem("page");
    if(!page) localStorage.setItem("page", 1);
    let basket = JSON.parse(localStorage.getItem("basket"))
    if(!basket){
        localStorage.setItem("basket", JSON.stringify({}))
    }

})()

document.getElementById('next-page').addEventListener("click", (e)=>{
console.log('sfsfsdf')
    e.preventDefault();
    let page = parseInt(localStorage.getItem("page"));
    if(!page) {
        page = 1;
    }
    localStorage.setItem("page", page + 1);
    let url = new URL(window.location.href)
    url.searchParams.set('page', page + 1)
    window.location.href = url.href;

})


document.getElementById('prev-page').addEventListener("click", (e)=>{
console.log('sfsfsdf')
    e.preventDefault();
    let page = parseInt(localStorage.getItem("page"));
    if(page > 1) {
        localStorage.setItem("page", page - 1);

        let url = new URL(window.location.href)
        url.searchParams.set('page', page - 1)
        window.location.href = url.href;

    }

})
document.getElementById('exampleModal').addEventListener('show.bs.modal', function (event) {
    console.log("hello")
    // Button that triggered the modal
    const button = event.relatedTarget;

    // Extract data from data-* attributes
    const title = button.getAttribute('data-bs-title');
    const content = button.getAttribute('data-bs-desc');

    // Update the modal's content
    const modalTitle = exampleModal.querySelector('.modal-title');
    const modalBodyContent = exampleModal.querySelector('.modal-body');

    modalTitle.textContent = title;
    modalBodyContent.textContent = content;
 });
