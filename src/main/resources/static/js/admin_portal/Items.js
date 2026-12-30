const itemsBtn = document.getElementById('items');
const thumbnailsBtn = document.getElementById('thumbnails');
const stocksBtn = document.getElementById('stocks');
const itemTable = document.getElementById('items-table');
const thumbnailsTable = document.getElementById('thumbnails-table');
const stocksTable = document.getElementById('stocks-table');
const insertBackdrop = document.getElementById('insert-backdrop');
const insertWindows = {
    items: document.getElementById('second-row'),
    thumbnails: document.getElementById('thumbnail-insert-window'),
    stocks: document.getElementById('stock-insert-window')
};

const tableTabs = [
    { button: itemsBtn, table: itemTable },
    { button: thumbnailsBtn, table: thumbnailsTable },
    { button: stocksBtn, table: stocksTable }
];

function showTable(selectedTab) {
    tableTabs.forEach(({ button, table }) => {
        const isSelected = button === selectedTab;
        button.classList.toggle('active', isSelected);
        button.setAttribute('aria-pressed', String(isSelected));
        table.hidden = !isSelected;
    });
}

document.querySelectorAll('.item-insert-form input[type="file"]').forEach((input) => {
    input.addEventListener('change', function () {
        const preview = this.closest('.position-relative').querySelector('.image-preview');
        const file = this.files[0];
        const previousUrl = preview.dataset.objectUrl;

        if (previousUrl) {
            URL.revokeObjectURL(previousUrl);
            delete preview.dataset.objectUrl;
        }

        if (!file || !file.type.startsWith('image/')) {
            preview.removeAttribute('src');
            preview.classList.remove('is-visible');
            return;
        }

        const imageUrl = URL.createObjectURL(file);
        preview.src = imageUrl;
        preview.dataset.objectUrl = imageUrl;
        preview.classList.add('is-visible');
    });
});

tableTabs.forEach(({ button }) => {
    button.addEventListener('click', () => showTable(button));
});

document.getElementById('discount').addEventListener('input', calculateFinalAmount);
document.getElementById('tax').addEventListener('input', calculateFinalAmount);

function openItemInsertForm() {
    const activeTab = tableTabs.find(({ button }) => button.classList.contains('active'));
    const selectedWindow = activeTab ? insertWindows[activeTab.button.id] : insertWindows.items;

    Object.values(insertWindows).forEach((insertWindow) => {
        insertWindow.style.display = 'none';
        insertWindow.setAttribute('aria-hidden', 'true');
    });

    selectedWindow.style.display = 'block';
    selectedWindow.setAttribute('aria-hidden', 'false');
    insertBackdrop.hidden = false;
    insertBackdrop.style.display = 'block';
}

function closeItemInsertForm() {
    Object.values(insertWindows).forEach((insertWindow) => {
        insertWindow.style.display = 'none';
        insertWindow.setAttribute('aria-hidden', 'true');
    });

    insertBackdrop.style.display = 'none';
    insertBackdrop.hidden = true;
}

document.addEventListener('keydown', (event) => {
    if (event.key === 'Escape') {
        closeItemInsertForm();
    }
});

function openItemEditForm(sku) {
    document.getElementById("third-row").style.display = "block";
}

function closeItemEditForm() {
    document.getElementById("third-row").style.display = "none";
};

allowEditing(true);

function permissiontoEdit(){
    const editbtn = document.getElementById("edit-button");
    let isActive = editbtn.classList.toggle("active");
    console.log("hello", isActive);
    allowEditing(!isActive);
}


function allowEditing(value) {
    document.getElementById("sku").disabled = value;
    document.getElementById("supplier").disabled = value;
    document.getElementById("brand-id").disabled = value;
    document.getElementById("description").disabled = value;
    document.getElementById("category").disabled = value;
    document.getElementById("unit-price").disabled = value;
    document.getElementById("quantity").disabled = value;
    document.getElementById("sold-count").disabled = value;
    document.getElementById("thumb-img").disabled = value;
    document.getElementById("thumb-img-name").disabled = value;
    document.getElementById("detail-img-name-01").disabled = value;
    document.getElementById("detail-img-name-02").disabled = value;
    document.getElementById("detail-img-01").disabled = value;
    document.getElementById("detail-img-02").disabled = value;
}

function confirmRemoveAlertOpen() {
    document.querySelector(".remove").classList.add("active");
    document.getElementById("remove-confirm-alert").style.display = "block";
}
function confirmRemoveAlertClose() {
    document.querySelector(".remove").classList.remove("active");
    document.getElementById("remove-confirm-alert").style.display = "none";
}

function calculateFinalAmount() {
    const unitPrice = parseFloat(document.getElementById("unit-price").value) || 0;
    const quantity = parseInt(document.getElementById("quantity").value) || 0;
    const discount = parseFloat(document.getElementById("discount").value) || 0;
    const tax = parseFloat(document.getElementById("tax").value) || 0;

    let subtotal = unitPrice;
    let discountAmount = subtotal * (discount / 100);
    let taxAmount = (subtotal - discountAmount) * (tax / 100);
    let finalAmount = subtotal - discountAmount + taxAmount;

    document.getElementById("final-amount").textContent = finalAmount.toFixed(2);
}




//   **** TRIGEINGS I MADE ********

//show what are available items
async function showItems(){

   try {
        let responseForShowAllItems = await fetch("/item/showAllItems");
            if( !responseForShowAllItems.ok){
                throw new Error("Failed to fetch items");
            }

            let finalResponseForShowAllItems = await responseForShowAllItems.json();

            console.log(finalResponseForShowAllItems);

            let tableRowsForShowingAvailbaleItems = "";

            finalResponseForShowAllItems.forEach(item => {
                tableRowsForShowingAvailbaleItems +=  `<tr>
                                                    <td><a href="#" onclick="openItemEditForm('${item.item_id}')"><b>${item.item_id}</b></a></td>
                                                        <td>${item.item_name}</td>
                                                        <td>${item.item_quantity}</td>
                                                        <td>${item.item_price}</td>
                                                        <td>${item.item_sold_count}</td>
                                                                                         </tr>`
            })

            let tablebody = document.getElementById("show-all-items-table-body");
            tablebody.innerHTML = tableRowsForShowingAvailbaleItems;

   } catch (error) {
        console.log(error);
   }
};

showItems();

async function insertItemData(url, dto, submit_message_id_name) {
        try {
                const insert_response = await fetch(url, {
                                                     method :"POST",
                                                     credentials: "include",
                                                     body: dto
                                                 });

                if(insert_response.status === 404) {
                    console.log(insert_response);
                    throw new Error(`Http Error : ${insert_response.status}`);
                }else if (insert_response.status === 500) {
                    console.log(insert_response);
                    throw new Error(`Http Error : ${insert_response.status}`);
                }else if(!insert_response === 201) {
                    console.log(`Http Error : ${insert_response.status}`)
                    throw new Error(`Http Error : ${insert_response.status}`)
                }

                setTimeout(() => {
                        let succeddItem_name = dto.sku;
                        document.querySelector("submission-result").style.display = block;
                        document.getElementById("submit_message_id_name").innerHTML = result + " " + succeddItem_name;
                    },3000)

                document.getElementById("submit-result").style.display = none;

            }catch (error) {
                console.error("Data insertion failed", error);
                const failedItem_name = dto.sku;
                document.querySelector("submission-result").style.display = block;
                document.getElementById(submit_message_id_name).innerHTML =  error.status + " " + failedItem_name + " insertion failed...";
            }
    }



//Inserting new item to the back
document.getElementById("item-insert-form").addEventListener("submit", function(e){

    e.preventDefault(); //stoping Relod the page

    let item_thumbnail_img = document.getElementById("thumbnail-img");
    let item_detail_img1 = document.getElementById("detail-img01");
    let item_detail_img2 = document.getElementById("detail-img02");

    let fileForThumbnailImg = item_thumbnail_img.files[0];
    let fileForDetailImg1 = item_detail_img1.files[0];
    let fileForDetailImg2 = item_detail_img2.files[0];


    let addingDTO = {
        item_name : document.getElementById("item-name").value,
        brand_item_id :document.getElementById("brand-item-id").value,
        item_quantity : document.getElementById("item-quantity").value,
        item_price : document.getElementById("item-price").value,
        item_sold_count : document.getElementById("item-sold-count").value,
        item_thumbnailimg_name : document.getElementById("thumbnail-img-name").value,
        item_detail_img1_name : document.getElementById("detail-img01-name").value,
        item_detail_img2_name : document.getElementById("detail-img02-name").value
    };

    console.log(addingDTO);

    let sendingDataForInsertingProduct = new FormData();

    sendingDataForInsertingProduct.append("addingDTO", new Blob([JSON.stringify(addingDTO)], { type: "application/json" }));
    sendingDataForInsertingProduct.append("fileForThumbnailImg", fileForThumbnailImg);
    sendingDataForInsertingProduct.append("fileForDetailImg1", fileForDetailImg1);
    sendingDataForInsertingProduct.append("fileForDetailImg2", fileForDetailImg2);

    insertItemData("/item/addProductOnTrendingItems", addingDTO, submission-message-insert-item);

    document.getElementById("trendingItemsInsertingForm").reset();

    thumbanail_img_preview.src="";
    detail_img01_preview.src="";
    detail_img02_preview.src="";
});


//Inseting new thumbnail to the back
document.getElementById("insert-thumbnail-form").addEventListener("submit", function(e){

    e.preventDefault(); //stoping Relod the page


    let insertingThumbnailDetails = {
        item_sku : document.getElementById('insert-thumbnail-sku').value,
        item_rowPrice : document.getElementById('insert-thumbnail-row-price').value,
        item_discountPrecentage : document.getElementById('thumbnail-insert-discount').value,
        item_latestDiscountAmount : document.getElementById('insert-thumbnail-discounted-price').value,
        item_availableCount : document.getElementById('insert-thumbnail-available-count').value,
        item_soldCount : document.getElementById('insert-thumbnail-sold-count').value,
        item_views : document.getElementById('insert-thumbnail-views').value,
        item_reviewRate : document.getElementById('insert-thumbnail-reviews').value,
        item_isActive : document.getElementById('insert-thumbnail-is-active').value
    };

   console.log(insertingThumbnailDetails);

    insertItemData("/item/addItemRnPDetails", insertingThumbnailDetails, submission-message-insert-thumbnail);
});


//Inserting new stock to the back
document.getElementById("insert-stock-form").addEventListener("submit", function(e){

    e.preventDefault(); //stoping Relod the page

    let insertingStockDetails = {
        item_sku : document.getElementById('insert-stock-sku').value,
        item_u : document.getElementById('insert-stock-units-per-pack').value,
        item_discountPrecentage : document.getElementById('insert-stock-number-of-packs').value,
        item_latestDiscountAmount : document.getElementById('insert-stock-pack-pricee').value,
        item_availableCount : document.getElementById('insert-stock-discount').value,
        item_soldCount : document.getElementById('insert-stock-discounted-pric').value
    };

   console.log(insertingStockDetails);

    insertItemData("/item/addNewItemStock", insertingStockDetails, "submission-message-insert-stock");
});


//Fetching Item Details...
async function getTableData(table_name, url, columns) {

    const table_Data_Response = await fetch(url, {
        method : "GET",
        credentials : "include",
    });

    if (!table_Data_Response.ok) {
        console.log(`HTTP ERROR : ${table_Data_Response.status}`);
    }

    table_Data_Response_json = table_Data_Response.json();

    const table_body = table_name.getElementByTagName("tbody")[0];

    table_Data_Response_json.forEach(function(record) {
        const row = table.insertRow();
        let i = 0;

        columns.forEach(function(one_col) {
            row.insertCell(i).innerText = record(i);
            i++;
            });
        });
};


function checkPressedButtons(){
    if(itemsBtn.getAttribute("aria-pressed") === "true") {
        const url = "/items";
        const column_no = 5;
        const columns = ["sku", "name", "quantity", "price", "soldCount"];
        getTableData("itemTable", url, columms);
    }else if(thumbnailsBtn.getAttribute("aria-pressed") === "true") {
        const url = "/items";
        const column_no = 5;
        const columns = ["sku", "thumbnailName", "rowPrice", "discountPrecentage", "calculatedPrice", "reviews", "views"];
        getTableData("thumbnailsTable", url, columns);
    }else{
        const url = "/items";
        const column_no = 5;
        const columns = ["stockId", "sku", "unitsPerPack", "units", "discountPrecentage", "price", "discountPrice", "description", "createdAt"];
        getTableData("stocksTable", url, columns);
    }
}
