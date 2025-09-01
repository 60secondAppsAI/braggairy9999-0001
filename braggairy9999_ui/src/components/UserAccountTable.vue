
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">User Accounts</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalUserAccounts = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalUserAccounts">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add UserAccount</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="UserAccountId" type="text" placeholder="Enter UserAccountId" v-model="userAccountToAdd.userAccountId"></base-input>
  <base-input label="UserId" type="text" placeholder="Enter UserId" v-model="userAccountToAdd.userId"></base-input>
  <base-input label="Username" type="text" placeholder="Enter Username" v-model="userAccountToAdd.username"></base-input>
  <base-input label="PasswordHash" type="text" placeholder="Enter PasswordHash" v-model="userAccountToAdd.passwordHash"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">UserAccounts</span>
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
            <a-table :columns="columnsBound" :data-source="userAccounts" :row-key="record => record.UserAccountId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="userAccountId" slot-scope="dataIndex">
	              	<router-link  :to="`/userAccount/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <UserAccountPictureView :userAccounts="userAccounts" />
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
import UserAccountService from "../services/UserAccountService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import UserAccountPictureView from './UserAccountPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const userAccountsColumns = [
  "userAccountId",
  "userAccountId"
]

export default {
  props: {
    userAccounts: {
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
    UserAccountPictureView
  },

  data() {
    return {
      modalUserAccounts: false,
        isTableView: false,

      columns: [
        {
          title: 'User Account Id',
		dataIndex: 'userAccountId',
          visible: true,
          scopedSlots: { customRender: 'userAccountId' },
          sorter: true
          //sorter: (a, b) => a.userAccountId - b.userAccountId,
          //sorter: (a, b) => a.userAccountId.localeCompare(b.userAccountId),
        },
        {
          title: 'User Id',
		dataIndex: 'userId',
          visible: true,
          scopedSlots: { customRender: 'userId' },
          sorter: true
          //sorter: (a, b) => a.userId - b.userId,
          //sorter: (a, b) => a.userId.localeCompare(b.userId),
        },
        {
          title: 'Username',
		dataIndex: 'username',
          visible: true,
          scopedSlots: { customRender: 'username' },
          sorter: true
          //sorter: (a, b) => a.username - b.username,
          //sorter: (a, b) => a.username.localeCompare(b.username),
        },
        {
          title: 'Password Hash',
		dataIndex: 'passwordHash',
          visible: true,
          scopedSlots: { customRender: 'passwordHash' },
          sorter: true
          //sorter: (a, b) => a.passwordHash - b.passwordHash,
          //sorter: (a, b) => a.passwordHash.localeCompare(b.passwordHash),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} userAccounts`,
			},

			userAccounts: [],
			userAccountToAdd: {},

			userAccountsTable: {
				columns: [...userAccountsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'userAccountId',           // Column to sort by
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
			this.$root.$emit('searchQueryForUserAccountsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderUserAccountsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let userAccountsTableData = [];
			for (let i = 0; i < this.userAccounts.length; i++) {
				userAccountsTableData.push({
					id: i,
					userAccountId: this.userAccounts[i].userAccountId,
					userAccountId: this.userAccounts[i].userAccountId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-user-accounts', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalUserAccounts = false;
	
	      const currentDate = new Date().getTime();
	      this.userAccountToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.userAccountToAdd);
	      console.log(jsonData);
	      
	      const res = await UserAccountService.addUserAccount(jsonData);
	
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
	    this.renderUserAccountsTable();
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

.userAccount-link {
	color: #11ba81;
}

</style>
