
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Resolutions</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalResolutions = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalResolutions">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Resolution</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="ResolutionId" type="text" placeholder="Enter ResolutionId" v-model="resolutionToAdd.resolutionId"></base-input>
  <base-input label="IssueId" type="text" placeholder="Enter IssueId" v-model="resolutionToAdd.issueId"></base-input>
  <base-input label="ResolvedDate" type="text" placeholder="Enter ResolvedDate" v-model="resolutionToAdd.resolvedDate"></base-input>
  <base-input label="Comments" type="text" placeholder="Enter Comments" v-model="resolutionToAdd.comments"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Resolutions</span>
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
            <a-table :columns="columnsBound" :data-source="resolutions" :row-key="record => record.ResolutionId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="resolutionId" slot-scope="dataIndex">
	              	<router-link  :to="`/resolution/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <ResolutionPictureView :resolutions="resolutions" />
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
import ResolutionService from "../services/ResolutionService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import ResolutionPictureView from './ResolutionPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const resolutionsColumns = [
  "resolutionId",
  "resolutionId"
]

export default {
  props: {
    resolutions: {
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
    ResolutionPictureView
  },

  data() {
    return {
      modalResolutions: false,
        isTableView: false,

      columns: [
        {
          title: 'Resolution Id',
		dataIndex: 'resolutionId',
          visible: true,
          scopedSlots: { customRender: 'resolutionId' },
          sorter: true
          //sorter: (a, b) => a.resolutionId - b.resolutionId,
          //sorter: (a, b) => a.resolutionId.localeCompare(b.resolutionId),
        },
        {
          title: 'Issue Id',
		dataIndex: 'issueId',
          visible: true,
          scopedSlots: { customRender: 'issueId' },
          sorter: true
          //sorter: (a, b) => a.issueId - b.issueId,
          //sorter: (a, b) => a.issueId.localeCompare(b.issueId),
        },
        {
          title: 'Resolved Date',
		dataIndex: 'resolvedDate',
          visible: true,
          scopedSlots: { customRender: 'resolvedDate' },
          sorter: true
          //sorter: (a, b) => a.resolvedDate - b.resolvedDate,
          //sorter: (a, b) => a.resolvedDate.localeCompare(b.resolvedDate),
        },
        {
          title: 'Comments',
		dataIndex: 'comments',
          visible: true,
          scopedSlots: { customRender: 'comments' },
          sorter: true
          //sorter: (a, b) => a.comments - b.comments,
          //sorter: (a, b) => a.comments.localeCompare(b.comments),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} resolutions`,
			},

			resolutions: [],
			resolutionToAdd: {},

			resolutionsTable: {
				columns: [...resolutionsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'resolutionId',           // Column to sort by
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
			this.$root.$emit('searchQueryForResolutionsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderResolutionsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let resolutionsTableData = [];
			for (let i = 0; i < this.resolutions.length; i++) {
				resolutionsTableData.push({
					id: i,
					resolutionId: this.resolutions[i].resolutionId,
					resolutionId: this.resolutions[i].resolutionId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-resolutions', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalResolutions = false;
	
	      const currentDate = new Date().getTime();
	      this.resolutionToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.resolutionToAdd);
	      console.log(jsonData);
	      
	      const res = await ResolutionService.addResolution(jsonData);
	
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
	    this.renderResolutionsTable();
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

.resolution-link {
	color: #11ba81;
}

</style>
