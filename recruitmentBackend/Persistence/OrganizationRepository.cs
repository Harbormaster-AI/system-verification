
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class OrganizationRepository : IOrganizationRepository
{
    private readonly ApplicationDbContext _db;

    public OrganizationRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<Organization?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.Organizations
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<Organization>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.Organizations
            .AsNoTracking()
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(Organization organization, CancellationToken cancellationToken)
    {
        _db.Organizations.Add(organization);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(Organization organization, CancellationToken cancellationToken)
    {
        _db.Organizations.Update(organization);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(Organization organization, CancellationToken cancellationToken)
    {
        _db.Organizations.Remove(organization);
        await _db.SaveChangesAsync(cancellationToken);
    }


    public async Task AddToDepartmentsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Departments
            .Where(department =>
                request.ChildIds.Contains(department.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    department =>
                        EF.Property<Guid?>(
                            department,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromDepartmentsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Departments
            .Where(department =>
                request.ChildIds.Contains(department.Id) &&
                EF.Property<Guid?>(
                    department,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    department =>
                        EF.Property<Guid?>(
                            department,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToRecruitersAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Recruiters
            .Where(recruiter =>
                request.ChildIds.Contains(recruiter.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    recruiter =>
                        EF.Property<Guid?>(
                            recruiter,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromRecruitersAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Recruiters
            .Where(recruiter =>
                request.ChildIds.Contains(recruiter.Id) &&
                EF.Property<Guid?>(
                    recruiter,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    recruiter =>
                        EF.Property<Guid?>(
                            recruiter,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToHiringManagersAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.HiringManagers
            .Where(hiringManager =>
                request.ChildIds.Contains(hiringManager.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    hiringManager =>
                        EF.Property<Guid?>(
                            hiringManager,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromHiringManagersAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.HiringManagers
            .Where(hiringManager =>
                request.ChildIds.Contains(hiringManager.Id) &&
                EF.Property<Guid?>(
                    hiringManager,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    hiringManager =>
                        EF.Property<Guid?>(
                            hiringManager,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToSourcingChannelsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.SourcingChannels
            .Where(sourcingChannel =>
                request.ChildIds.Contains(sourcingChannel.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    sourcingChannel =>
                        EF.Property<Guid?>(
                            sourcingChannel,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromSourcingChannelsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.SourcingChannels
            .Where(sourcingChannel =>
                request.ChildIds.Contains(sourcingChannel.Id) &&
                EF.Property<Guid?>(
                    sourcingChannel,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    sourcingChannel =>
                        EF.Property<Guid?>(
                            sourcingChannel,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToVendorAgreementsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.VendorAgreements
            .Where(vendorAgreement =>
                request.ChildIds.Contains(vendorAgreement.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    vendorAgreement =>
                        EF.Property<Guid?>(
                            vendorAgreement,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromVendorAgreementsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.VendorAgreements
            .Where(vendorAgreement =>
                request.ChildIds.Contains(vendorAgreement.Id) &&
                EF.Property<Guid?>(
                    vendorAgreement,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    vendorAgreement =>
                        EF.Property<Guid?>(
                            vendorAgreement,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToJobRequisitionsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.JobRequisitions
            .Where(jobRequisition =>
                request.ChildIds.Contains(jobRequisition.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    jobRequisition =>
                        EF.Property<Guid?>(
                            jobRequisition,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromJobRequisitionsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.JobRequisitions
            .Where(jobRequisition =>
                request.ChildIds.Contains(jobRequisition.Id) &&
                EF.Property<Guid?>(
                    jobRequisition,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    jobRequisition =>
                        EF.Property<Guid?>(
                            jobRequisition,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }

}
