import Vue from "vue";
import VueRouter from "vue-router";
import DefaultLayout from "@/layouts/DefaultLayout.vue";
import MyDashboard from  '@/pages/MyDashboard.vue';
import Propertys from  '@/pages/Propertys.vue';
import PropertyDetail from  '@/pages/PropertyDetail.vue';
import Owners from  '@/pages/Owners.vue';
import OwnerDetail from  '@/pages/OwnerDetail.vue';
import Bookings from  '@/pages/Bookings.vue';
import BookingDetail from  '@/pages/BookingDetail.vue';
import Guests from  '@/pages/Guests.vue';
import GuestDetail from  '@/pages/GuestDetail.vue';
import Payments from  '@/pages/Payments.vue';
import PaymentDetail from  '@/pages/PaymentDetail.vue';
import Reviews from  '@/pages/Reviews.vue';
import ReviewDetail from  '@/pages/ReviewDetail.vue';
import Amenitys from  '@/pages/Amenitys.vue';
import AmenityDetail from  '@/pages/AmenityDetail.vue';
import PropertyAmenitys from  '@/pages/PropertyAmenitys.vue';
import PropertyAmenityDetail from  '@/pages/PropertyAmenityDetail.vue';
import Images from  '@/pages/Images.vue';
import ImageDetail from  '@/pages/ImageDetail.vue';
import Issues from  '@/pages/Issues.vue';
import IssueDetail from  '@/pages/IssueDetail.vue';
import Resolutions from  '@/pages/Resolutions.vue';
import ResolutionDetail from  '@/pages/ResolutionDetail.vue';
import Services from  '@/pages/Services.vue';
import ServiceDetail from  '@/pages/ServiceDetail.vue';
import PropertyServices from  '@/pages/PropertyServices.vue';
import PropertyServiceDetail from  '@/pages/PropertyServiceDetail.vue';
import Discounts from  '@/pages/Discounts.vue';
import DiscountDetail from  '@/pages/DiscountDetail.vue';
import Transactions from  '@/pages/Transactions.vue';
import TransactionDetail from  '@/pages/TransactionDetail.vue';
import UserAccounts from  '@/pages/UserAccounts.vue';
import UserAccountDetail from  '@/pages/UserAccountDetail.vue';
import Users from  '@/pages/Users.vue';
import UserDetail from  '@/pages/UserDetail.vue';
import Complaints from  '@/pages/Complaints.vue';
import ComplaintDetail from  '@/pages/ComplaintDetail.vue';
import Responses from  '@/pages/Responses.vue';
import ResponseDetail from  '@/pages/ResponseDetail.vue';
import Invoices from  '@/pages/Invoices.vue';
import InvoiceDetail from  '@/pages/InvoiceDetail.vue';

Vue.use(VueRouter);

const routes = [
  {
    path: "/",
    name: "home",
    component: () => import("../views/HomeView.vue"),
			redirect: '/propertys',
																				  },
  
  {
    path: '/mydashboard',
    name: 'MyDashboard',
    layout: DefaultLayout,
    component: MyDashboard,
    meta: { hideHeader: false },
  },
 

	{
		path: '/propertys',
		name: 'Propertys',
		layout: DefaultLayout,
		component: Propertys,
	},
	{
	    path: '/property/:propertyId', 
	    name: 'PropertyDetail',
		layout: DefaultLayout,
	    component: PropertyDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/owners',
		name: 'Owners',
		layout: DefaultLayout,
		component: Owners,
	},
	{
	    path: '/owner/:ownerId', 
	    name: 'OwnerDetail',
		layout: DefaultLayout,
	    component: OwnerDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/bookings',
		name: 'Bookings',
		layout: DefaultLayout,
		component: Bookings,
	},
	{
	    path: '/booking/:bookingId', 
	    name: 'BookingDetail',
		layout: DefaultLayout,
	    component: BookingDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/guests',
		name: 'Guests',
		layout: DefaultLayout,
		component: Guests,
	},
	{
	    path: '/guest/:guestId', 
	    name: 'GuestDetail',
		layout: DefaultLayout,
	    component: GuestDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/payments',
		name: 'Payments',
		layout: DefaultLayout,
		component: Payments,
	},
	{
	    path: '/payment/:paymentId', 
	    name: 'PaymentDetail',
		layout: DefaultLayout,
	    component: PaymentDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/reviews',
		name: 'Reviews',
		layout: DefaultLayout,
		component: Reviews,
	},
	{
	    path: '/review/:reviewId', 
	    name: 'ReviewDetail',
		layout: DefaultLayout,
	    component: ReviewDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/amenitys',
		name: 'Amenitys',
		layout: DefaultLayout,
		component: Amenitys,
	},
	{
	    path: '/amenity/:amenityId', 
	    name: 'AmenityDetail',
		layout: DefaultLayout,
	    component: AmenityDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/propertyAmenitys',
		name: 'PropertyAmenitys',
		layout: DefaultLayout,
		component: PropertyAmenitys,
	},
	{
	    path: '/propertyAmenity/:propertyAmenityId', 
	    name: 'PropertyAmenityDetail',
		layout: DefaultLayout,
	    component: PropertyAmenityDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/images',
		name: 'Images',
		layout: DefaultLayout,
		component: Images,
	},
	{
	    path: '/image/:imageId', 
	    name: 'ImageDetail',
		layout: DefaultLayout,
	    component: ImageDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/issues',
		name: 'Issues',
		layout: DefaultLayout,
		component: Issues,
	},
	{
	    path: '/issue/:issueId', 
	    name: 'IssueDetail',
		layout: DefaultLayout,
	    component: IssueDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/resolutions',
		name: 'Resolutions',
		layout: DefaultLayout,
		component: Resolutions,
	},
	{
	    path: '/resolution/:resolutionId', 
	    name: 'ResolutionDetail',
		layout: DefaultLayout,
	    component: ResolutionDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/services',
		name: 'Services',
		layout: DefaultLayout,
		component: Services,
	},
	{
	    path: '/service/:serviceId', 
	    name: 'ServiceDetail',
		layout: DefaultLayout,
	    component: ServiceDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/propertyServices',
		name: 'PropertyServices',
		layout: DefaultLayout,
		component: PropertyServices,
	},
	{
	    path: '/propertyService/:propertyServiceId', 
	    name: 'PropertyServiceDetail',
		layout: DefaultLayout,
	    component: PropertyServiceDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/discounts',
		name: 'Discounts',
		layout: DefaultLayout,
		component: Discounts,
	},
	{
	    path: '/discount/:discountId', 
	    name: 'DiscountDetail',
		layout: DefaultLayout,
	    component: DiscountDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/transactions',
		name: 'Transactions',
		layout: DefaultLayout,
		component: Transactions,
	},
	{
	    path: '/transaction/:transactionId', 
	    name: 'TransactionDetail',
		layout: DefaultLayout,
	    component: TransactionDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/userAccounts',
		name: 'UserAccounts',
		layout: DefaultLayout,
		component: UserAccounts,
	},
	{
	    path: '/userAccount/:userAccountId', 
	    name: 'UserAccountDetail',
		layout: DefaultLayout,
	    component: UserAccountDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/users',
		name: 'Users',
		layout: DefaultLayout,
		component: Users,
	},
	{
	    path: '/user/:userId', 
	    name: 'UserDetail',
		layout: DefaultLayout,
	    component: UserDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/complaints',
		name: 'Complaints',
		layout: DefaultLayout,
		component: Complaints,
	},
	{
	    path: '/complaint/:complaintId', 
	    name: 'ComplaintDetail',
		layout: DefaultLayout,
	    component: ComplaintDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/responses',
		name: 'Responses',
		layout: DefaultLayout,
		component: Responses,
	},
	{
	    path: '/response/:responseId', 
	    name: 'ResponseDetail',
		layout: DefaultLayout,
	    component: ResponseDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/invoices',
		name: 'Invoices',
		layout: DefaultLayout,
		component: Invoices,
	},
	{
	    path: '/invoice/:invoiceId', 
	    name: 'InvoiceDetail',
		layout: DefaultLayout,
	    component: InvoiceDetail,
	    props: true // Pass route params as props to the component
  	},
];

const router = new VueRouter({
  mode: "hash",
  base: process.env.BASE_URL,
  routes,
});

export default router;
