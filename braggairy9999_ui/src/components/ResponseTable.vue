
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Responses</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalResponses = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalResponses">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Response</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="ResponseId" type="text" placeholder="Enter ResponseId" v-model="responseToAdd.responseId"></base-input>
  <base-input label="ComplaintId" type="text" placeholder="Enter ComplaintId" v-model="responseToAdd.complaintId"></base-input>
  <base-input label="ResponseText" type="text" placeholder="Enter ResponseText" v-model="responseToAdd.responseText"></base-input>
  <base-input label="Date" type="text" placeholder="Enter Date" v-model="responseToAdd.date"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Responses</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="responses" :row-key="record => record.ResponseId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="responseId" slot-scope="dataIndex">
	              	<router-link  :to="`/response/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <ResponsePictureView :responses="responses" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import ResponseService from "../services/ResponseService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import ResponsePictureView from './ResponsePictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const responsesColumns = [
  "responseId",
  "responseId"
]

export default {
  props: {
    responses: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    ResponsePictureView
  },

  data() {
    return {
      modalResponses: false,
        isTableView: false,

      columns: [
        {
          title: 'Response Id',
		dataIndex: 'responseId',
          visible: true,
          scopedSlots: { customRender: 'responseId' },
          sorter: true
          //sorter: (a, b) => a.responseId - b.responseId,
          //sorter: (a, b) => a.responseId.localeCompare(b.responseId),
        },
        {
          title: 'Complaint Id',
		dataIndex: 'complaintId',
          visible: true,
          scopedSlots: { customRender: 'complaintId' },
          sorter: true
          //sorter: (a, b) => a.complaintId - b.complaintId,
          //sorter: (a, b) => a.complaintId.localeCompare(b.complaintId),
        },
        {
          title: 'Response Text',
		dataIndex: 'responseText',
          visible: true,
          scopedSlots: { customRender: 'responseText' },
          sorter: true
          //sorter: (a, b) => a.responseText - b.responseText,
          //sorter: (a, b) => a.responseText.localeCompare(b.responseText),
        },
        {
          title: 'Date',
		dataIndex: 'date',
          visible: true,
          scopedSlots: { customRender: 'date' },
          sorter: true
          //sorter: (a, b) => a.date - b.date,
          //sorter: (a, b) => a.date.localeCompare(b.date),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} responses`,
			},

			responses: [],
			responseToAdd: {},

			responsesTable: {
				columns: [...responsesColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'responseId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForResponsesChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderResponsesTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let responsesTableData = [];
			for (let i = 0; i < this.responses.length; i++) {
				responsesTableData.push({
					id: i,
					responseId: this.responses[i].responseId,
					responseId: this.responses[i].responseId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-responses', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToPropertyDetail(id) {
	      this.$router.push({ name: 'PropertyDetail', params: { propertyId: id.toString() }})
	    },
	    routingToOwnerDetail(id) {
	      this.$router.push({ name: 'OwnerDetail', params: { ownerId: id.toString() }})
	    },
	    routingToBookingDetail(id) {
	      this.$router.push({ name: 'BookingDetail', params: { bookingId: id.toString() }})
	    },
	    routingToGuestDetail(id) {
	      this.$router.push({ name: 'GuestDetail', params: { guestId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToAmenityDetail(id) {
	      this.$router.push({ name: 'AmenityDetail', params: { amenityId: id.toString() }})
	    },
	    routingToPropertyAmenityDetail(id) {
	      this.$router.push({ name: 'PropertyAmenityDetail', params: { propertyAmenityId: id.toString() }})
	    },
	    routingToImageDetail(id) {
	      this.$router.push({ name: 'ImageDetail', params: { imageId: id.toString() }})
	    },
	    routingToIssueDetail(id) {
	      this.$router.push({ name: 'IssueDetail', params: { issueId: id.toString() }})
	    },
	    routingToResolutionDetail(id) {
	      this.$router.push({ name: 'ResolutionDetail', params: { resolutionId: id.toString() }})
	    },
	    routingToServiceDetail(id) {
	      this.$router.push({ name: 'ServiceDetail', params: { serviceId: id.toString() }})
	    },
	    routingToPropertyServiceDetail(id) {
	      this.$router.push({ name: 'PropertyServiceDetail', params: { propertyServiceId: id.toString() }})
	    },
	    routingToDiscountDetail(id) {
	      this.$router.push({ name: 'DiscountDetail', params: { discountId: id.toString() }})
	    },
	    routingToTransactionDetail(id) {
	      this.$router.push({ name: 'TransactionDetail', params: { transactionId: id.toString() }})
	    },
	    routingToUserAccountDetail(id) {
	      this.$router.push({ name: 'UserAccountDetail', params: { userAccountId: id.toString() }})
	    },
	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToComplaintDetail(id) {
	      this.$router.push({ name: 'ComplaintDetail', params: { complaintId: id.toString() }})
	    },
	    routingToResponseDetail(id) {
	      this.$router.push({ name: 'ResponseDetail', params: { responseId: id.toString() }})
	    },
	    routingToInvoiceDetail(id) {
	      this.$router.push({ name: 'InvoiceDetail', params: { invoiceId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalResponses = false;
	
	      const currentDate = new Date().getTime();
	      this.responseToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.responseToAdd);
	      console.log(jsonData);
	      
	      const res = await ResponseService.addResponse(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderResponsesTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.response-link {
	color: #11ba81;
}

</style>
