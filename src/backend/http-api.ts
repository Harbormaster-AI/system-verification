import axios, { AxiosInstance } from "axios";

import {
    BackendAPI,
    PaginationOptions
} from "./api.js";

import {
Organization,
Department,
Recruiter,
HiringManager,
Employee,
Agency,
AgencyRecruiter,
VendorAgreement,
SourcingChannel,
JobRequisition,
JobPosting,
Candidate,
Resume,
WorkExperience,
Education,
Certification,
Skill,
Application,
ApplicationStageHistory,
Interview,
InterviewFeedback,
Assessment,
Offer,
OfferApproval,
BackgroundCheck,
Referral,
Communication,
Employment,
OnboardingTask,
} from "./types.js";

export class HttpBackendAPI implements BackendAPI {

    private readonly http: AxiosInstance;

    constructor(
        baseURL: string = process.env.BACKEND_URL || "http://localhost:8080"
    ) {
        this.http = axios.create({
            baseURL,
            timeout: Number(process.env.BACKEND_TIMEOUT) || 30000,
            headers: {
                "Content-Type": "application/json"
            }
        });

        this.http.interceptors.request.use(config => {
            const token = process.env.BACKEND_TOKEN;

            if (token) {
                config.headers.Authorization = `Bearer ${token}`;
            }

            return config;
        });
    }


    organization = {
        find: async (id: string): Promise<Organization | null> => {
            const response = await this.http.post(`/Organization/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Organization[]> => {
            const response = await this.http.post(`/Organization/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Organization): Promise<Organization> => {
            const response = await this.http.post(`/Organization/create`, input);
            return response.data;
        },

        update: async (args: Organization ): Promise<Organization> => {
            const response = await this.http.put(`/Organization/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Organization/delete/`,  { id } );
            return response.data;
        },


        getDepartments: async (parentId: string): Promise<Department[]> => {
            const response = await this.http.put(`/Organization/getDepartments/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToDepartments: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Organization/addToDepartments/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromDepartments: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Organization/removeFromDepartments/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getRecruiters: async (parentId: string): Promise<Recruiter[]> => {
            const response = await this.http.put(`/Organization/getRecruiters/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToRecruiters: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Organization/addToRecruiters/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromRecruiters: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Organization/removeFromRecruiters/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getHiringManagers: async (parentId: string): Promise<HiringManager[]> => {
            const response = await this.http.put(`/Organization/getHiringManagers/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToHiringManagers: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Organization/addToHiringManagers/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromHiringManagers: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Organization/removeFromHiringManagers/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getSourcingChannels: async (parentId: string): Promise<SourcingChannel[]> => {
            const response = await this.http.put(`/Organization/getSourcingChannels/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToSourcingChannels: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Organization/addToSourcingChannels/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromSourcingChannels: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Organization/removeFromSourcingChannels/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getVendorAgreements: async (parentId: string): Promise<VendorAgreement[]> => {
            const response = await this.http.put(`/Organization/getVendorAgreements/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToVendorAgreements: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Organization/addToVendorAgreements/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromVendorAgreements: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Organization/removeFromVendorAgreements/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getJobRequisitions: async (parentId: string): Promise<JobRequisition[]> => {
            const response = await this.http.put(`/Organization/getJobRequisitions/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToJobRequisitions: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Organization/addToJobRequisitions/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromJobRequisitions: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Organization/removeFromJobRequisitions/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    department = {
        find: async (id: string): Promise<Department | null> => {
            const response = await this.http.post(`/Department/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Department[]> => {
            const response = await this.http.post(`/Department/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Department): Promise<Department> => {
            const response = await this.http.post(`/Department/create`, input);
            return response.data;
        },

        update: async (args: Department ): Promise<Department> => {
            const response = await this.http.put(`/Department/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Department/delete/`,  { id } );
            return response.data;
        },


        getOrganization: async (parentId: string): Promise<Organization | null> => {
            const response = await this.http.put(`/Department/getOrganization`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Department/assignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Department/unassignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getHiringManagers: async (parentId: string): Promise<HiringManager[]> => {
            const response = await this.http.put(`/Department/getHiringManagers/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToHiringManagers: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Department/addToHiringManagers/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromHiringManagers: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Department/removeFromHiringManagers/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getRecruiters: async (parentId: string): Promise<Recruiter[]> => {
            const response = await this.http.put(`/Department/getRecruiters/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToRecruiters: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Department/addToRecruiters/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromRecruiters: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Department/removeFromRecruiters/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getEmployees: async (parentId: string): Promise<Employee[]> => {
            const response = await this.http.put(`/Department/getEmployees/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToEmployees: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Department/addToEmployees/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromEmployees: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Department/removeFromEmployees/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getJobRequisitions: async (parentId: string): Promise<JobRequisition[]> => {
            const response = await this.http.put(`/Department/getJobRequisitions/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToJobRequisitions: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Department/addToJobRequisitions/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromJobRequisitions: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Department/removeFromJobRequisitions/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    recruiter = {
        find: async (id: string): Promise<Recruiter | null> => {
            const response = await this.http.post(`/Recruiter/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Recruiter[]> => {
            const response = await this.http.post(`/Recruiter/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Recruiter): Promise<Recruiter> => {
            const response = await this.http.post(`/Recruiter/create`, input);
            return response.data;
        },

        update: async (args: Recruiter ): Promise<Recruiter> => {
            const response = await this.http.put(`/Recruiter/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Recruiter/delete/`,  { id } );
            return response.data;
        },


        getOrganization: async (parentId: string): Promise<Organization | null> => {
            const response = await this.http.put(`/Recruiter/getOrganization`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Recruiter/assignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Recruiter/unassignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getDepartment: async (parentId: string): Promise<Department | null> => {
            const response = await this.http.put(`/Recruiter/getDepartment`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignDepartment: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Recruiter/assignDepartment`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignDepartment: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Recruiter/unassignDepartment`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getManagedRequisitions: async (parentId: string): Promise<JobRequisition[]> => {
            const response = await this.http.put(`/Recruiter/getManagedRequisitions/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToManagedRequisitions: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Recruiter/addToManagedRequisitions/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromManagedRequisitions: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Recruiter/removeFromManagedRequisitions/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getOwnedApplications: async (parentId: string): Promise<Application[]> => {
            const response = await this.http.put(`/Recruiter/getOwnedApplications/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToOwnedApplications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Recruiter/addToOwnedApplications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromOwnedApplications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Recruiter/removeFromOwnedApplications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getCommunications: async (parentId: string): Promise<Communication[]> => {
            const response = await this.http.put(`/Recruiter/getCommunications/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToCommunications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Recruiter/addToCommunications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromCommunications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Recruiter/removeFromCommunications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    hiringManager = {
        find: async (id: string): Promise<HiringManager | null> => {
            const response = await this.http.post(`/HiringManager/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<HiringManager[]> => {
            const response = await this.http.post(`/HiringManager/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: HiringManager): Promise<HiringManager> => {
            const response = await this.http.post(`/HiringManager/create`, input);
            return response.data;
        },

        update: async (args: HiringManager ): Promise<HiringManager> => {
            const response = await this.http.put(`/HiringManager/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/HiringManager/delete/`,  { id } );
            return response.data;
        },


        getOrganization: async (parentId: string): Promise<Organization | null> => {
            const response = await this.http.put(`/HiringManager/getOrganization`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/HiringManager/assignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/HiringManager/unassignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getDepartment: async (parentId: string): Promise<Department | null> => {
            const response = await this.http.put(`/HiringManager/getDepartment`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignDepartment: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/HiringManager/assignDepartment`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignDepartment: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/HiringManager/unassignDepartment`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getJobRequisitions: async (parentId: string): Promise<JobRequisition[]> => {
            const response = await this.http.put(`/HiringManager/getJobRequisitions/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToJobRequisitions: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/HiringManager/addToJobRequisitions/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromJobRequisitions: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/HiringManager/removeFromJobRequisitions/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    employee = {
        find: async (id: string): Promise<Employee | null> => {
            const response = await this.http.post(`/Employee/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Employee[]> => {
            const response = await this.http.post(`/Employee/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Employee): Promise<Employee> => {
            const response = await this.http.post(`/Employee/create`, input);
            return response.data;
        },

        update: async (args: Employee ): Promise<Employee> => {
            const response = await this.http.put(`/Employee/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Employee/delete/`,  { id } );
            return response.data;
        },


        getOrganization: async (parentId: string): Promise<Organization | null> => {
            const response = await this.http.put(`/Employee/getOrganization`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Employee/assignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Employee/unassignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getDepartment: async (parentId: string): Promise<Department | null> => {
            const response = await this.http.put(`/Employee/getDepartment`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignDepartment: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Employee/assignDepartment`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignDepartment: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Employee/unassignDepartment`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getInterviewFeedbacks: async (parentId: string): Promise<InterviewFeedback[]> => {
            const response = await this.http.put(`/Employee/getInterviewFeedbacks/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToInterviewFeedbacks: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Employee/addToInterviewFeedbacks/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromInterviewFeedbacks: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Employee/removeFromInterviewFeedbacks/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getReferralsMade: async (parentId: string): Promise<Referral[]> => {
            const response = await this.http.put(`/Employee/getReferralsMade/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToReferralsMade: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Employee/addToReferralsMade/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromReferralsMade: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Employee/removeFromReferralsMade/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getOfferApprovals: async (parentId: string): Promise<OfferApproval[]> => {
            const response = await this.http.put(`/Employee/getOfferApprovals/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToOfferApprovals: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Employee/addToOfferApprovals/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromOfferApprovals: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Employee/removeFromOfferApprovals/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    agency = {
        find: async (id: string): Promise<Agency | null> => {
            const response = await this.http.post(`/Agency/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Agency[]> => {
            const response = await this.http.post(`/Agency/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Agency): Promise<Agency> => {
            const response = await this.http.post(`/Agency/create`, input);
            return response.data;
        },

        update: async (args: Agency ): Promise<Agency> => {
            const response = await this.http.put(`/Agency/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Agency/delete/`,  { id } );
            return response.data;
        },


        getRecruiters: async (parentId: string): Promise<AgencyRecruiter[]> => {
            const response = await this.http.put(`/Agency/getRecruiters/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToRecruiters: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Agency/addToRecruiters/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromRecruiters: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Agency/removeFromRecruiters/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getVendorAgreements: async (parentId: string): Promise<VendorAgreement[]> => {
            const response = await this.http.put(`/Agency/getVendorAgreements/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToVendorAgreements: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Agency/addToVendorAgreements/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromVendorAgreements: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Agency/removeFromVendorAgreements/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getBackgroundChecks: async (parentId: string): Promise<BackgroundCheck[]> => {
            const response = await this.http.put(`/Agency/getBackgroundChecks/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToBackgroundChecks: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Agency/addToBackgroundChecks/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromBackgroundChecks: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Agency/removeFromBackgroundChecks/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    agencyRecruiter = {
        find: async (id: string): Promise<AgencyRecruiter | null> => {
            const response = await this.http.post(`/AgencyRecruiter/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<AgencyRecruiter[]> => {
            const response = await this.http.post(`/AgencyRecruiter/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: AgencyRecruiter): Promise<AgencyRecruiter> => {
            const response = await this.http.post(`/AgencyRecruiter/create`, input);
            return response.data;
        },

        update: async (args: AgencyRecruiter ): Promise<AgencyRecruiter> => {
            const response = await this.http.put(`/AgencyRecruiter/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/AgencyRecruiter/delete/`,  { id } );
            return response.data;
        },


        getAgency: async (parentId: string): Promise<Agency | null> => {
            const response = await this.http.put(`/AgencyRecruiter/getAgency`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignAgency: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/AgencyRecruiter/assignAgency`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignAgency: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/AgencyRecruiter/unassignAgency`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getSubmittedApplications: async (parentId: string): Promise<Application[]> => {
            const response = await this.http.put(`/AgencyRecruiter/getSubmittedApplications/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToSubmittedApplications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/AgencyRecruiter/addToSubmittedApplications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromSubmittedApplications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/AgencyRecruiter/removeFromSubmittedApplications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getReferrals: async (parentId: string): Promise<Referral[]> => {
            const response = await this.http.put(`/AgencyRecruiter/getReferrals/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToReferrals: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/AgencyRecruiter/addToReferrals/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromReferrals: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/AgencyRecruiter/removeFromReferrals/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    vendorAgreement = {
        find: async (id: string): Promise<VendorAgreement | null> => {
            const response = await this.http.post(`/VendorAgreement/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<VendorAgreement[]> => {
            const response = await this.http.post(`/VendorAgreement/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: VendorAgreement): Promise<VendorAgreement> => {
            const response = await this.http.post(`/VendorAgreement/create`, input);
            return response.data;
        },

        update: async (args: VendorAgreement ): Promise<VendorAgreement> => {
            const response = await this.http.put(`/VendorAgreement/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/VendorAgreement/delete/`,  { id } );
            return response.data;
        },


        getOrganization: async (parentId: string): Promise<Organization | null> => {
            const response = await this.http.put(`/VendorAgreement/getOrganization`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/VendorAgreement/assignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/VendorAgreement/unassignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getAgency: async (parentId: string): Promise<Agency | null> => {
            const response = await this.http.put(`/VendorAgreement/getAgency`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignAgency: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/VendorAgreement/assignAgency`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignAgency: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/VendorAgreement/unassignAgency`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


};



    sourcingChannel = {
        find: async (id: string): Promise<SourcingChannel | null> => {
            const response = await this.http.post(`/SourcingChannel/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<SourcingChannel[]> => {
            const response = await this.http.post(`/SourcingChannel/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: SourcingChannel): Promise<SourcingChannel> => {
            const response = await this.http.post(`/SourcingChannel/create`, input);
            return response.data;
        },

        update: async (args: SourcingChannel ): Promise<SourcingChannel> => {
            const response = await this.http.put(`/SourcingChannel/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/SourcingChannel/delete/`,  { id } );
            return response.data;
        },


        getOrganization: async (parentId: string): Promise<Organization | null> => {
            const response = await this.http.put(`/SourcingChannel/getOrganization`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/SourcingChannel/assignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/SourcingChannel/unassignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getJobPostings: async (parentId: string): Promise<JobPosting[]> => {
            const response = await this.http.put(`/SourcingChannel/getJobPostings/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToJobPostings: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/SourcingChannel/addToJobPostings/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromJobPostings: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/SourcingChannel/removeFromJobPostings/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    jobRequisition = {
        find: async (id: string): Promise<JobRequisition | null> => {
            const response = await this.http.post(`/JobRequisition/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<JobRequisition[]> => {
            const response = await this.http.post(`/JobRequisition/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: JobRequisition): Promise<JobRequisition> => {
            const response = await this.http.post(`/JobRequisition/create`, input);
            return response.data;
        },

        update: async (args: JobRequisition ): Promise<JobRequisition> => {
            const response = await this.http.put(`/JobRequisition/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/JobRequisition/delete/`,  { id } );
            return response.data;
        },


        getOrganization: async (parentId: string): Promise<Organization | null> => {
            const response = await this.http.put(`/JobRequisition/getOrganization`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/JobRequisition/assignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/JobRequisition/unassignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getDepartment: async (parentId: string): Promise<Department | null> => {
            const response = await this.http.put(`/JobRequisition/getDepartment`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignDepartment: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/JobRequisition/assignDepartment`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignDepartment: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/JobRequisition/unassignDepartment`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getHiringManager: async (parentId: string): Promise<HiringManager | null> => {
            const response = await this.http.put(`/JobRequisition/getHiringManager`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignHiringManager: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/JobRequisition/assignHiringManager`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignHiringManager: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/JobRequisition/unassignHiringManager`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getRecruiter: async (parentId: string): Promise<Recruiter | null> => {
            const response = await this.http.put(`/JobRequisition/getRecruiter`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignRecruiter: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/JobRequisition/assignRecruiter`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignRecruiter: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/JobRequisition/unassignRecruiter`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getJobPostings: async (parentId: string): Promise<JobPosting[]> => {
            const response = await this.http.put(`/JobRequisition/getJobPostings/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToJobPostings: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/JobRequisition/addToJobPostings/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromJobPostings: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/JobRequisition/removeFromJobPostings/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getApplications: async (parentId: string): Promise<Application[]> => {
            const response = await this.http.put(`/JobRequisition/getApplications/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToApplications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/JobRequisition/addToApplications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromApplications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/JobRequisition/removeFromApplications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    jobPosting = {
        find: async (id: string): Promise<JobPosting | null> => {
            const response = await this.http.post(`/JobPosting/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<JobPosting[]> => {
            const response = await this.http.post(`/JobPosting/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: JobPosting): Promise<JobPosting> => {
            const response = await this.http.post(`/JobPosting/create`, input);
            return response.data;
        },

        update: async (args: JobPosting ): Promise<JobPosting> => {
            const response = await this.http.put(`/JobPosting/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/JobPosting/delete/`,  { id } );
            return response.data;
        },


        getRequisition: async (parentId: string): Promise<JobRequisition | null> => {
            const response = await this.http.put(`/JobPosting/getRequisition`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignRequisition: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/JobPosting/assignRequisition`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignRequisition: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/JobPosting/unassignRequisition`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getChannels: async (parentId: string): Promise<SourcingChannel[]> => {
            const response = await this.http.put(`/JobPosting/getChannels/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToChannels: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/JobPosting/addToChannels/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromChannels: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/JobPosting/removeFromChannels/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getApplications: async (parentId: string): Promise<Application[]> => {
            const response = await this.http.put(`/JobPosting/getApplications/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToApplications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/JobPosting/addToApplications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromApplications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/JobPosting/removeFromApplications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    candidate = {
        find: async (id: string): Promise<Candidate | null> => {
            const response = await this.http.post(`/Candidate/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Candidate[]> => {
            const response = await this.http.post(`/Candidate/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Candidate): Promise<Candidate> => {
            const response = await this.http.post(`/Candidate/create`, input);
            return response.data;
        },

        update: async (args: Candidate ): Promise<Candidate> => {
            const response = await this.http.put(`/Candidate/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Candidate/delete/`,  { id } );
            return response.data;
        },


        getApplications: async (parentId: string): Promise<Application[]> => {
            const response = await this.http.put(`/Candidate/getApplications/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToApplications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Candidate/addToApplications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromApplications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Candidate/removeFromApplications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getResumes: async (parentId: string): Promise<Resume[]> => {
            const response = await this.http.put(`/Candidate/getResumes/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToResumes: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Candidate/addToResumes/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromResumes: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Candidate/removeFromResumes/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getReferrals: async (parentId: string): Promise<Referral[]> => {
            const response = await this.http.put(`/Candidate/getReferrals/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToReferrals: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Candidate/addToReferrals/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromReferrals: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Candidate/removeFromReferrals/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getCommunications: async (parentId: string): Promise<Communication[]> => {
            const response = await this.http.put(`/Candidate/getCommunications/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToCommunications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Candidate/addToCommunications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromCommunications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Candidate/removeFromCommunications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    resume = {
        find: async (id: string): Promise<Resume | null> => {
            const response = await this.http.post(`/Resume/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Resume[]> => {
            const response = await this.http.post(`/Resume/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Resume): Promise<Resume> => {
            const response = await this.http.post(`/Resume/create`, input);
            return response.data;
        },

        update: async (args: Resume ): Promise<Resume> => {
            const response = await this.http.put(`/Resume/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Resume/delete/`,  { id } );
            return response.data;
        },


        getCandidate: async (parentId: string): Promise<Candidate | null> => {
            const response = await this.http.put(`/Resume/getCandidate`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignCandidate: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Resume/assignCandidate`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignCandidate: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Resume/unassignCandidate`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getExperiences: async (parentId: string): Promise<WorkExperience[]> => {
            const response = await this.http.put(`/Resume/getExperiences/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToExperiences: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Resume/addToExperiences/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromExperiences: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Resume/removeFromExperiences/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getEducations: async (parentId: string): Promise<Education[]> => {
            const response = await this.http.put(`/Resume/getEducations/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToEducations: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Resume/addToEducations/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromEducations: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Resume/removeFromEducations/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getCertifications: async (parentId: string): Promise<Certification[]> => {
            const response = await this.http.put(`/Resume/getCertifications/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToCertifications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Resume/addToCertifications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromCertifications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Resume/removeFromCertifications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getSkills: async (parentId: string): Promise<Skill[]> => {
            const response = await this.http.put(`/Resume/getSkills/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToSkills: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Resume/addToSkills/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromSkills: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Resume/removeFromSkills/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    workExperience = {
        find: async (id: string): Promise<WorkExperience | null> => {
            const response = await this.http.post(`/WorkExperience/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<WorkExperience[]> => {
            const response = await this.http.post(`/WorkExperience/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: WorkExperience): Promise<WorkExperience> => {
            const response = await this.http.post(`/WorkExperience/create`, input);
            return response.data;
        },

        update: async (args: WorkExperience ): Promise<WorkExperience> => {
            const response = await this.http.put(`/WorkExperience/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/WorkExperience/delete/`,  { id } );
            return response.data;
        },


        getResume: async (parentId: string): Promise<Resume | null> => {
            const response = await this.http.put(`/WorkExperience/getResume`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignResume: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/WorkExperience/assignResume`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignResume: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/WorkExperience/unassignResume`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


};



    education = {
        find: async (id: string): Promise<Education | null> => {
            const response = await this.http.post(`/Education/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Education[]> => {
            const response = await this.http.post(`/Education/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Education): Promise<Education> => {
            const response = await this.http.post(`/Education/create`, input);
            return response.data;
        },

        update: async (args: Education ): Promise<Education> => {
            const response = await this.http.put(`/Education/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Education/delete/`,  { id } );
            return response.data;
        },


        getResume: async (parentId: string): Promise<Resume | null> => {
            const response = await this.http.put(`/Education/getResume`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignResume: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Education/assignResume`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignResume: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Education/unassignResume`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


};



    certification = {
        find: async (id: string): Promise<Certification | null> => {
            const response = await this.http.post(`/Certification/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Certification[]> => {
            const response = await this.http.post(`/Certification/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Certification): Promise<Certification> => {
            const response = await this.http.post(`/Certification/create`, input);
            return response.data;
        },

        update: async (args: Certification ): Promise<Certification> => {
            const response = await this.http.put(`/Certification/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Certification/delete/`,  { id } );
            return response.data;
        },


        getResume: async (parentId: string): Promise<Resume | null> => {
            const response = await this.http.put(`/Certification/getResume`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignResume: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Certification/assignResume`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignResume: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Certification/unassignResume`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


};



    skill = {
        find: async (id: string): Promise<Skill | null> => {
            const response = await this.http.post(`/Skill/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Skill[]> => {
            const response = await this.http.post(`/Skill/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Skill): Promise<Skill> => {
            const response = await this.http.post(`/Skill/create`, input);
            return response.data;
        },

        update: async (args: Skill ): Promise<Skill> => {
            const response = await this.http.put(`/Skill/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Skill/delete/`,  { id } );
            return response.data;
        },


        getResumes: async (parentId: string): Promise<Resume[]> => {
            const response = await this.http.put(`/Skill/getResumes/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToResumes: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Skill/addToResumes/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromResumes: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Skill/removeFromResumes/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    application = {
        find: async (id: string): Promise<Application | null> => {
            const response = await this.http.post(`/Application/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Application[]> => {
            const response = await this.http.post(`/Application/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Application): Promise<Application> => {
            const response = await this.http.post(`/Application/create`, input);
            return response.data;
        },

        update: async (args: Application ): Promise<Application> => {
            const response = await this.http.put(`/Application/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Application/delete/`,  { id } );
            return response.data;
        },


        getCandidate: async (parentId: string): Promise<Candidate | null> => {
            const response = await this.http.put(`/Application/getCandidate`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignCandidate: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Application/assignCandidate`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignCandidate: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Application/unassignCandidate`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getRequisition: async (parentId: string): Promise<JobRequisition | null> => {
            const response = await this.http.put(`/Application/getRequisition`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignRequisition: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Application/assignRequisition`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignRequisition: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Application/unassignRequisition`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getJobPosting: async (parentId: string): Promise<JobPosting | null> => {
            const response = await this.http.put(`/Application/getJobPosting`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignJobPosting: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Application/assignJobPosting`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignJobPosting: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Application/unassignJobPosting`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getRecruiter: async (parentId: string): Promise<Recruiter | null> => {
            const response = await this.http.put(`/Application/getRecruiter`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignRecruiter: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Application/assignRecruiter`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignRecruiter: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Application/unassignRecruiter`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getAgencyRecruiter: async (parentId: string): Promise<AgencyRecruiter | null> => {
            const response = await this.http.put(`/Application/getAgencyRecruiter`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignAgencyRecruiter: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Application/assignAgencyRecruiter`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignAgencyRecruiter: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Application/unassignAgencyRecruiter`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getResume: async (parentId: string): Promise<Resume | null> => {
            const response = await this.http.put(`/Application/getResume`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignResume: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Application/assignResume`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignResume: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Application/unassignResume`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getOffer: async (parentId: string): Promise<Offer | null> => {
            const response = await this.http.put(`/Application/getOffer`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignOffer: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Application/assignOffer`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignOffer: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Application/unassignOffer`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getInterviews: async (parentId: string): Promise<Interview[]> => {
            const response = await this.http.put(`/Application/getInterviews/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToInterviews: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Application/addToInterviews/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromInterviews: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Application/removeFromInterviews/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getAssessments: async (parentId: string): Promise<Assessment[]> => {
            const response = await this.http.put(`/Application/getAssessments/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToAssessments: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Application/addToAssessments/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromAssessments: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Application/removeFromAssessments/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getBackgroundChecks: async (parentId: string): Promise<BackgroundCheck[]> => {
            const response = await this.http.put(`/Application/getBackgroundChecks/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToBackgroundChecks: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Application/addToBackgroundChecks/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromBackgroundChecks: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Application/removeFromBackgroundChecks/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getStageHistory: async (parentId: string): Promise<ApplicationStageHistory[]> => {
            const response = await this.http.put(`/Application/getStageHistory/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToStageHistory: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Application/addToStageHistory/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromStageHistory: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Application/removeFromStageHistory/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getCommunications: async (parentId: string): Promise<Communication[]> => {
            const response = await this.http.put(`/Application/getCommunications/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToCommunications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Application/addToCommunications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromCommunications: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Application/removeFromCommunications/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    applicationStageHistory = {
        find: async (id: string): Promise<ApplicationStageHistory | null> => {
            const response = await this.http.post(`/ApplicationStageHistory/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<ApplicationStageHistory[]> => {
            const response = await this.http.post(`/ApplicationStageHistory/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: ApplicationStageHistory): Promise<ApplicationStageHistory> => {
            const response = await this.http.post(`/ApplicationStageHistory/create`, input);
            return response.data;
        },

        update: async (args: ApplicationStageHistory ): Promise<ApplicationStageHistory> => {
            const response = await this.http.put(`/ApplicationStageHistory/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/ApplicationStageHistory/delete/`,  { id } );
            return response.data;
        },


        getApplication: async (parentId: string): Promise<Application | null> => {
            const response = await this.http.put(`/ApplicationStageHistory/getApplication`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignApplication: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/ApplicationStageHistory/assignApplication`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignApplication: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/ApplicationStageHistory/unassignApplication`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


};



    interview = {
        find: async (id: string): Promise<Interview | null> => {
            const response = await this.http.post(`/Interview/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Interview[]> => {
            const response = await this.http.post(`/Interview/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Interview): Promise<Interview> => {
            const response = await this.http.post(`/Interview/create`, input);
            return response.data;
        },

        update: async (args: Interview ): Promise<Interview> => {
            const response = await this.http.put(`/Interview/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Interview/delete/`,  { id } );
            return response.data;
        },


        getApplication: async (parentId: string): Promise<Application | null> => {
            const response = await this.http.put(`/Interview/getApplication`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignApplication: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Interview/assignApplication`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignApplication: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Interview/unassignApplication`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getInterviewers: async (parentId: string): Promise<Employee[]> => {
            const response = await this.http.put(`/Interview/getInterviewers/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToInterviewers: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Interview/addToInterviewers/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromInterviewers: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Interview/removeFromInterviewers/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


        getFeedback: async (parentId: string): Promise<InterviewFeedback[]> => {
            const response = await this.http.put(`/Interview/getFeedback/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToFeedback: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Interview/addToFeedback/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromFeedback: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Interview/removeFromFeedback/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    interviewFeedback = {
        find: async (id: string): Promise<InterviewFeedback | null> => {
            const response = await this.http.post(`/InterviewFeedback/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<InterviewFeedback[]> => {
            const response = await this.http.post(`/InterviewFeedback/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: InterviewFeedback): Promise<InterviewFeedback> => {
            const response = await this.http.post(`/InterviewFeedback/create`, input);
            return response.data;
        },

        update: async (args: InterviewFeedback ): Promise<InterviewFeedback> => {
            const response = await this.http.put(`/InterviewFeedback/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/InterviewFeedback/delete/`,  { id } );
            return response.data;
        },


        getInterview: async (parentId: string): Promise<Interview | null> => {
            const response = await this.http.put(`/InterviewFeedback/getInterview`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignInterview: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/InterviewFeedback/assignInterview`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignInterview: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/InterviewFeedback/unassignInterview`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getInterviewer: async (parentId: string): Promise<Employee | null> => {
            const response = await this.http.put(`/InterviewFeedback/getInterviewer`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignInterviewer: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/InterviewFeedback/assignInterviewer`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignInterviewer: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/InterviewFeedback/unassignInterviewer`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


};



    assessment = {
        find: async (id: string): Promise<Assessment | null> => {
            const response = await this.http.post(`/Assessment/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Assessment[]> => {
            const response = await this.http.post(`/Assessment/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Assessment): Promise<Assessment> => {
            const response = await this.http.post(`/Assessment/create`, input);
            return response.data;
        },

        update: async (args: Assessment ): Promise<Assessment> => {
            const response = await this.http.put(`/Assessment/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Assessment/delete/`,  { id } );
            return response.data;
        },


        getApplication: async (parentId: string): Promise<Application | null> => {
            const response = await this.http.put(`/Assessment/getApplication`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignApplication: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Assessment/assignApplication`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignApplication: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Assessment/unassignApplication`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


};



    offer = {
        find: async (id: string): Promise<Offer | null> => {
            const response = await this.http.post(`/Offer/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Offer[]> => {
            const response = await this.http.post(`/Offer/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Offer): Promise<Offer> => {
            const response = await this.http.post(`/Offer/create`, input);
            return response.data;
        },

        update: async (args: Offer ): Promise<Offer> => {
            const response = await this.http.put(`/Offer/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Offer/delete/`,  { id } );
            return response.data;
        },


        getApplication: async (parentId: string): Promise<Application | null> => {
            const response = await this.http.put(`/Offer/getApplication`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignApplication: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Offer/assignApplication`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignApplication: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Offer/unassignApplication`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getApprovals: async (parentId: string): Promise<OfferApproval[]> => {
            const response = await this.http.put(`/Offer/getApprovals/`,
                {
                    parentId
                }
            );
            return response.data;
        },

        addToApprovals: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Offer/addToApprovals/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },

        removeFromApprovals: async (parentId: string,childIds: string[]): Promise<Boolean> => {
            const response = await this.http.put(`/Offer/removeFromApprovals/`,
                {
                    parentId,
                    childIds
                }
            );
            return true;
        },


};



    offerApproval = {
        find: async (id: string): Promise<OfferApproval | null> => {
            const response = await this.http.post(`/OfferApproval/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<OfferApproval[]> => {
            const response = await this.http.post(`/OfferApproval/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: OfferApproval): Promise<OfferApproval> => {
            const response = await this.http.post(`/OfferApproval/create`, input);
            return response.data;
        },

        update: async (args: OfferApproval ): Promise<OfferApproval> => {
            const response = await this.http.put(`/OfferApproval/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/OfferApproval/delete/`,  { id } );
            return response.data;
        },


        getOffer: async (parentId: string): Promise<Offer | null> => {
            const response = await this.http.put(`/OfferApproval/getOffer`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignOffer: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/OfferApproval/assignOffer`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignOffer: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/OfferApproval/unassignOffer`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getApprover: async (parentId: string): Promise<Employee | null> => {
            const response = await this.http.put(`/OfferApproval/getApprover`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignApprover: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/OfferApproval/assignApprover`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignApprover: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/OfferApproval/unassignApprover`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


};



    backgroundCheck = {
        find: async (id: string): Promise<BackgroundCheck | null> => {
            const response = await this.http.post(`/BackgroundCheck/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<BackgroundCheck[]> => {
            const response = await this.http.post(`/BackgroundCheck/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: BackgroundCheck): Promise<BackgroundCheck> => {
            const response = await this.http.post(`/BackgroundCheck/create`, input);
            return response.data;
        },

        update: async (args: BackgroundCheck ): Promise<BackgroundCheck> => {
            const response = await this.http.put(`/BackgroundCheck/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/BackgroundCheck/delete/`,  { id } );
            return response.data;
        },


        getApplication: async (parentId: string): Promise<Application | null> => {
            const response = await this.http.put(`/BackgroundCheck/getApplication`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignApplication: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/BackgroundCheck/assignApplication`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignApplication: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/BackgroundCheck/unassignApplication`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getAgency: async (parentId: string): Promise<Agency | null> => {
            const response = await this.http.put(`/BackgroundCheck/getAgency`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignAgency: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/BackgroundCheck/assignAgency`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignAgency: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/BackgroundCheck/unassignAgency`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


};



    referral = {
        find: async (id: string): Promise<Referral | null> => {
            const response = await this.http.post(`/Referral/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Referral[]> => {
            const response = await this.http.post(`/Referral/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Referral): Promise<Referral> => {
            const response = await this.http.post(`/Referral/create`, input);
            return response.data;
        },

        update: async (args: Referral ): Promise<Referral> => {
            const response = await this.http.put(`/Referral/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Referral/delete/`,  { id } );
            return response.data;
        },


        getCandidate: async (parentId: string): Promise<Candidate | null> => {
            const response = await this.http.put(`/Referral/getCandidate`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignCandidate: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Referral/assignCandidate`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignCandidate: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Referral/unassignCandidate`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getReferrerEmployee: async (parentId: string): Promise<Employee | null> => {
            const response = await this.http.put(`/Referral/getReferrerEmployee`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignReferrerEmployee: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Referral/assignReferrerEmployee`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignReferrerEmployee: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Referral/unassignReferrerEmployee`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getReferrerAgencyRecruiter: async (parentId: string): Promise<AgencyRecruiter | null> => {
            const response = await this.http.put(`/Referral/getReferrerAgencyRecruiter`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignReferrerAgencyRecruiter: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Referral/assignReferrerAgencyRecruiter`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignReferrerAgencyRecruiter: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Referral/unassignReferrerAgencyRecruiter`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


};



    communication = {
        find: async (id: string): Promise<Communication | null> => {
            const response = await this.http.post(`/Communication/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Communication[]> => {
            const response = await this.http.post(`/Communication/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Communication): Promise<Communication> => {
            const response = await this.http.post(`/Communication/create`, input);
            return response.data;
        },

        update: async (args: Communication ): Promise<Communication> => {
            const response = await this.http.put(`/Communication/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Communication/delete/`,  { id } );
            return response.data;
        },


        getApplication: async (parentId: string): Promise<Application | null> => {
            const response = await this.http.put(`/Communication/getApplication`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignApplication: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Communication/assignApplication`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignApplication: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Communication/unassignApplication`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getSenderRecruiter: async (parentId: string): Promise<Recruiter | null> => {
            const response = await this.http.put(`/Communication/getSenderRecruiter`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignSenderRecruiter: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Communication/assignSenderRecruiter`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignSenderRecruiter: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Communication/unassignSenderRecruiter`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getRecipientCandidate: async (parentId: string): Promise<Candidate | null> => {
            const response = await this.http.put(`/Communication/getRecipientCandidate`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignRecipientCandidate: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Communication/assignRecipientCandidate`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignRecipientCandidate: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Communication/unassignRecipientCandidate`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


};



    employment = {
        find: async (id: string): Promise<Employment | null> => {
            const response = await this.http.post(`/Employment/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<Employment[]> => {
            const response = await this.http.post(`/Employment/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: Employment): Promise<Employment> => {
            const response = await this.http.post(`/Employment/create`, input);
            return response.data;
        },

        update: async (args: Employment ): Promise<Employment> => {
            const response = await this.http.put(`/Employment/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/Employment/delete/`,  { id } );
            return response.data;
        },


        getOffer: async (parentId: string): Promise<Offer | null> => {
            const response = await this.http.put(`/Employment/getOffer`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignOffer: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Employment/assignOffer`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignOffer: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Employment/unassignOffer`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getCandidate: async (parentId: string): Promise<Candidate | null> => {
            const response = await this.http.put(`/Employment/getCandidate`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignCandidate: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Employment/assignCandidate`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignCandidate: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Employment/unassignCandidate`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getOrganization: async (parentId: string): Promise<Organization | null> => {
            const response = await this.http.put(`/Employment/getOrganization`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Employment/assignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignOrganization: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Employment/unassignOrganization`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getDepartment: async (parentId: string): Promise<Department | null> => {
            const response = await this.http.put(`/Employment/getDepartment`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignDepartment: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Employment/assignDepartment`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignDepartment: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/Employment/unassignDepartment`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


};



    onboardingTask = {
        find: async (id: string): Promise<OnboardingTask | null> => {
            const response = await this.http.post(`/OnboardingTask/post`,
                {
                    id
                }
            );
            return response.data;
        },

        findAll: async (paginationOptions?: PaginationOptions): Promise<OnboardingTask[]> => {
            const response = await this.http.post(`/OnboardingTask/`,
                {
                    pageSize: paginationOptions?.pageSize,
                    after: paginationOptions?.after
                }
            );

            return response.data;
        },

        add: async ( input: OnboardingTask): Promise<OnboardingTask> => {
            const response = await this.http.post(`/OnboardingTask/create`, input);
            return response.data;
        },

        update: async (args: OnboardingTask ): Promise<OnboardingTask> => {
            const response = await this.http.put(`/OnboardingTask/update/`, args );
            return response.data;
        },

        remove: async ( id: string ): Promise<boolean> => {
            const response = await this.http.post( `/OnboardingTask/delete/`,  { id } );
            return response.data;
        },


        getEmployment: async (parentId: string): Promise<Employment | null> => {
            const response = await this.http.put(`/OnboardingTask/getEmployment`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignEmployment: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/OnboardingTask/assignEmployment`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignEmployment: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/OnboardingTask/unassignEmployment`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getAssigneeCandidate: async (parentId: string): Promise<Candidate | null> => {
            const response = await this.http.put(`/OnboardingTask/getAssigneeCandidate`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignAssigneeCandidate: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/OnboardingTask/assignAssigneeCandidate`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignAssigneeCandidate: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/OnboardingTask/unassignAssigneeCandidate`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getAssigneeRecruiter: async (parentId: string): Promise<Recruiter | null> => {
            const response = await this.http.put(`/OnboardingTask/getAssigneeRecruiter`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignAssigneeRecruiter: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/OnboardingTask/assignAssigneeRecruiter`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignAssigneeRecruiter: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/OnboardingTask/unassignAssigneeRecruiter`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


        getRelatedOffer: async (parentId: string): Promise<Offer | null> => {
            const response = await this.http.put(`/OnboardingTask/getRelatedOffer`,
                {
                    parentId
                }
            );
            return response.data;
        },

        assignRelatedOffer: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/OnboardingTask/assignRelatedOffer`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },

        unassignRelatedOffer: async (parentId: string,childId: string): Promise<Boolean> => {
            const response = await this.http.put(`/OnboardingTask/unassignRelatedOffer`,
                {
                    parentId,
                    childId
                }
            );
            return true;
        },


};

}