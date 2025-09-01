<template> 


    <div>
        <div class="row card-container">
            <div class="col userAccount-card" v-for="userAccount in userAccounts" :key="userAccount.userAccountId">
                <div class="userAccount-info">
                
                         <div class="userAccount-image">
                            <img :src="require('@/assets/a01.png')" alt="UserAccount image" class="userAccount-img" />
                        </div>

        		<div class="userAccount-name"><a :href="'#userAccount/' +  userAccount.userAccountId"  target="_blank" class="userAccount-link">{{ userAccount.userId }}</a></div>
		  	        		<div class="userAccount-detail">{{ userAccount.username }}</div>
	        		<div class="userAccount-detail">{{ userAccount.passwordHash }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        userAccounts: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.userAccount-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.userAccount-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.userAccount-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.userAccount-info {
    margin-top: 0px;
}

.userAccount-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.userAccount-details p {
    margin-top: 0px;
    text-align: left;
}

.userAccount-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.userAccount-image {
	height: 200px;

}

.userAccount-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
